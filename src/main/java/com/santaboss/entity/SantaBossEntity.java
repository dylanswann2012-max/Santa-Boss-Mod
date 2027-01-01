package com.santaboss.entity;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class SantaBossEntity extends Monster {
    private final ServerBossEvent bossEvent = new ServerBossEvent(
            Component.literal("§c§lSanta Claus"),
            BossEvent.BossBarColor.RED,
            BossEvent.BossBarOverlay.PROGRESS
    );

    private int attackCooldown = 0;
    private int phase = 1;
    private int presentThrowCooldown = 0;

    public SantaBossEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.xpReward = 150;
        this.setPersistenceRequired();
    }

    public static AttributeSupplier.Builder createSantaAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 350.0)
                .add(Attributes.MOVEMENT_SPEED, 0.34)
                .add(Attributes.ATTACK_DAMAGE, 14.0)
                .add(Attributes.FOLLOW_RANGE, 48.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.85)
                .add(Attributes.ARMOR, 10.0)
                .add(Attributes.ARMOR_TOUGHNESS, 4.0);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.15, true));
        this.goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 16.0f));
        this.goalSelector.addGoal(3, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(4, new WaterAvoidingRandomStrollGoal(this, 0.85));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public void tick() {
        super.tick();

        if (!this.level().isClientSide) {
            this.bossEvent.setProgress(this.getHealth() / this.getMaxHealth());

            // Phase transition
            if (this.getHealth() < this.getMaxHealth() * 0.5f && phase == 1) {
                phase = 2;
                this.level().players().forEach(p ->
                        p.sendSystemMessage(Component.literal("§c§lSanta enters Phase 2: The Naughty List is open!"))
                );
                this.playSound(SoundEvents.ELDER_GUARDIAN_CURSE, 1.5f, 0.8f);
            }

            if (attackCooldown > 0) attackCooldown--;
            if (presentThrowCooldown > 0) presentThrowCooldown--;

            // Special present throw attack
            LivingEntity target = this.getTarget();
            if (target != null && presentThrowCooldown <= 0 && this.distanceTo(target) < 18.0) {
                if (this.getRandom().nextInt(phase == 2 ? 25 : 45) == 0) {
                    performPresentAttack(target);
                    presentThrowCooldown = phase == 2 ? 40 : 70;
                }
            }
        }
    }

    private void performPresentAttack(LivingEntity target) {
        // Damage + strong knockback
        target.hurt(this.damageSources().mobAttack(this), phase == 2 ? 10.0f : 7.0f);
        double dx = target.getX() - this.getX();
        double dz = target.getZ() - this.getZ();
        target.setDeltaMovement(dx * 0.55, 0.55, dz * 0.55);
        target.hurtMarked = true;

        this.playSound(SoundEvents.SNOWBALL_THROW, 1.8f, 0.5f);
        this.level().players().forEach(p ->
                p.displayClientMessage(Component.literal("§a§lSanta hurls a present!"), true)
        );
    }

    @Override
    public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        this.bossEvent.addPlayer(player);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        this.bossEvent.removePlayer(player);
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.VILLAGER_YES;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.PLAYER_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.PLAYER_LEVELUP;
    }

    @Override
    public void die(DamageSource source) {
        super.die(source);
        if (!this.level().isClientSide) {
            this.level().players().forEach(p ->
                    p.sendSystemMessage(Component.literal("§a§lHo Ho Ho! Santa has been defeated! Merry Christmas!"))
            );
        }
    }

    @Override
    public boolean removeWhenFarAway(double distance) {
        return false;
    }
}
