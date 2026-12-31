package com.santaboss.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.entity.boss.ServerBossBar;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class SantaBossEntity extends HostileEntity {
 private final ServerBossBar bossBar = new ServerBossBar(
 Text.literal("§c§lSanta Claus"),
 BossBar.Color.RED,
 BossBar.Style.PROGRESS
 );

 private int attackCooldown = 0;
 private int phase = 1;

 public SantaBossEntity(EntityType<? extends HostileEntity> entityType, World world) {
 super(entityType, world);
 this.experiencePoints = 100;
 this.setPersistent();
 }

 public static DefaultAttributeContainer.Builder createAttributes() {
 return HostileEntity.createHostileAttributes()
 .add(EntityAttributes.GENERIC_MAX_HEALTH, 300.0)
 .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.32)
 .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 12.0)
 .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 48.0)
 .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.8)
 .add(EntityAttributes.GENERIC_ARMOR, 8.0);
 }

 @Override
 protected void initGoals() {
 this.goalSelector.add(0, new SwimGoal(this));
 this.goalSelector.add(1, new MeleeAttackGoal(this, 1.1, false));
 this.goalSelector.add(2, new LookAtEntityGoal(this, PlayerEntity.class, 16.0f));
 this.goalSelector.add(3, new LookAroundGoal(this));
 this.goalSelector.add(4, new WanderAroundFarGoal(this, 0.8));

 this.targetSelector.add(1, new RevengeGoal(this));
 this.targetSelector.add(2, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
 }

 @Override
 public void tick() {
 super.tick();

 if (!this.getWorld().isClient) {
 this.bossBar.setPercent(this.getHealth() / this.getMaxHealth());

 if (this.getHealth() < this.getMaxHealth() * 0.5f && phase == 1) {
 phase = 2;
 this.getWorld().getPlayers().forEach(p ->
 p.sendMessage(Text.literal("§c§lSanta enters Phase 2: Naughty List Activated!"), false)
 );
 }

 if (attackCooldown > 0) attackCooldown--;

 // Special attack: throw presents (snowballs styled as gifts)
 if (attackCooldown <= 0 && this.getTarget() != null && this.distanceTo(this.getTarget()) < 20) {
 if (this.getRandom().nextInt(40) == 0) {
 this.performPresentAttack();
 attackCooldown = 60;
 }
 }
 }
 }

 private void performPresentAttack() {
 LivingEntity target = this.getTarget();
 if (target == null) return;

 // Simple knockback + damage for now
 target.damage(this.getDamageSources().mobAttack(this), 8.0f);
 target.addVelocity(
 (target.getX() - this.getX()) * 0.4,
 0.4,
 (target.getZ() - this.getZ()) * 0.4
 );
 this.playSound(SoundEvents.ENTITY_SNOWBALL_THROW, 1.5f, 0.6f);
 this.getWorld().getPlayers().forEach(p ->
 p.sendMessage(Text.literal("§aSanta throws a present!"), true)
 );
 }

 @Override
 public void onStartedTrackingBy(ServerPlayerEntity player) {
 super.onStartedTrackingBy(player);
 this.bossBar.addPlayer(player);
 }

 @Override
 public void onStoppedTrackingBy(ServerPlayerEntity player) {
 super.onStoppedTrackingBy(player);
 this.bossBar.removePlayer(player);
 }

 @Override
 protected SoundEvent getAmbientSound() {
 return SoundEvents.ENTITY_VILLAGER_YES;
 }

 @Override
 protected SoundEvent getHurtSound(DamageSource source) {
 return SoundEvents.ENTITY_PLAYER_HURT;
 }

 @Override
 protected SoundEvent getDeathSound() {
 return SoundEvents.ENTITY_PLAYER_LEVELUP;
 }

 @Override
 public void onDeath(DamageSource source) {
 super.onDeath(source);
 if (!this.getWorld().isClient) {
 this.getWorld().getPlayers().forEach(p ->
 p.sendMessage(Text.literal("§a§lHo Ho Ho! Santa has been defeated! Merry Christmas!"), false)
 );
 }
 }
}
