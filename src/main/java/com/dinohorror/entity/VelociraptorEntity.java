package com.dinohorror.entity;

import com.dinohorror.DinoHorrorSounds;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.Entity;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.BlockState;
import net.minecraft.entity.ai.attributes.AttributeModifierMap;
import net.minecraft.entity.ai.attributes.Attributes;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.monster.MonsterEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.World;

public class VelociraptorEntity extends MonsterEntity {
    public VelociraptorEntity(EntityType<? extends MonsterEntity> type, World world) {
        super(type, world);
    }

    public static AttributeModifierMap.MutableAttribute createAttributes() {
        return MonsterEntity.func_234295_eP_()
            .createMutableAttribute(Attributes.MAX_HEALTH, 26.0D)
            .createMutableAttribute(Attributes.MOVEMENT_SPEED, 0.34D)
            .createMutableAttribute(Attributes.ATTACK_DAMAGE, 5.0D)
            .createMutableAttribute(Attributes.FOLLOW_RANGE, 32.0D);
    }

    // Velociraptors do not hiss: stay quiet while roaming.
    @Override
    protected SoundEvent getAmbientSound() {
        return null;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return DinoHorrorSounds.RAPTOR_GROWL.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return DinoHorrorSounds.RAPTOR_GROWL.get();
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(DinoHorrorSounds.RAPTOR_STEP.get(), 0.22F, 0.82F + this.rand.nextFloat() * 0.18F);
    }

    @Override
    public boolean attackEntityAsMob(Entity target) {
        boolean hit = super.attackEntityAsMob(target);
        if (hit) {
            this.playSound(DinoHorrorSounds.RAPTOR_GROWL.get(), 0.95F, 0.9F + this.rand.nextFloat() * 0.2F);
        }
        return hit;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new SwimGoal(this));
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.25D, true));
        this.goalSelector.addGoal(3, new WaterAvoidingRandomWalkingGoal(this, 0.9D));
        this.goalSelector.addGoal(4, new LookAtGoal(this, PlayerEntity.class, 12.0F));
        this.goalSelector.addGoal(5, new RandomWalkingGoal(this, 0.8D));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, PlayerEntity.class, true));
    }
}