package com.barnacle.farm_life_renewed.entity.mob;

import com.barnacle.farm_life_renewed.registry.FLREntities;
import com.barnacle.farm_life_renewed.registry.FLRSoundEvents;
import com.barnacle.farm_life_renewed.registry.FLRItems;
import com.platypushasnohat.sinew.entity.base.AnimatedTamableAnimal;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.Nullable;

public class DomesticTribull extends AnimatedTamableAnimal {

    private static final int MILK_COOLDOWN_TICKS = 24000;
    private static final String NBT_MILK_COOLDOWN = "MilkCooldown";

    private int milkCooldown = 0;

    public DomesticTribull(EntityType<? extends DomesticTribull> type, Level worldIn) {
        super(type, worldIn);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.15D, false) {
            @Override
            public boolean canUse() {
                return !DomesticTribull.this.isBaby() && super.canUse();
            }

            @Override
            public boolean canContinueToUse() {
                return !DomesticTribull.this.isBaby() && super.canContinueToUse();
            }
        });
        this.goalSelector.addGoal(2, new BreedGoal(this, 1.0D));
        this.goalSelector.addGoal(3, new TemptGoal(this, 1.25D, stack -> stack.is(Items.BEETROOT), false));
        this.goalSelector.addGoal(4, new FollowParentGoal(this, 1.25D));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(0, new HurtByTargetGoal(this) {
            @Override
            public boolean canUse() {
                return !DomesticTribull.this.isBaby() && super.canUse();
            }
        });
    }

    @Override
    public void setTarget(@Nullable LivingEntity target) {
        if (this.isBaby()) {
            super.setTarget(null);
            return;
        }
        super.setTarget(target);
    }

    public static AttributeSupplier.Builder registerAttributes() {
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 14.0D).add(Attributes.MOVEMENT_SPEED, 0.2D).add(Attributes.ATTACK_DAMAGE, 2.5D);
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        if (this.milkCooldown > 0) {
            this.milkCooldown--;
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putInt(NBT_MILK_COOLDOWN, this.milkCooldown);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);
        if (itemstack.is(Items.BUCKET) && !this.isBaby()) {
            if (!this.level().isClientSide) {
                if (this.milkCooldown > 0) {
                    return InteractionResult.PASS;
                }

                this.level().playSound(null, this, SoundEvents.COW_MILK, this.getSoundSource(), 1.0F, 1.0F);
                ItemStack milkStack = FLRItems.TRIBULL_MILK.get().getDefaultInstance();

                if (player.getAbilities().instabuild) {
                    if (!player.getInventory().contains(milkStack)) {
                        player.getInventory().add(milkStack);
                    }
                } else {
                    ItemStack result = ItemUtils.createFilledResult(itemstack, player, milkStack, false);
                    player.setItemInHand(hand, result);
                }

                this.milkCooldown = MILK_COOLDOWN_TICKS;
                setAggressive(true);
                setTarget(player);
            }
            return InteractionResult.sidedSuccess(this.level().isClientSide);
        }
        return super.mobInteract(player, hand);
    }

    public boolean isFood(ItemStack stack) {
        return stack.getItem() == Items.BEETROOT;
    }

    protected SoundEvent getAmbientSound() {
        return FLRSoundEvents.DOMESTIC_TRIBULL_AMBIENT.get();
    }

    protected SoundEvent getHurtSound(DamageSource damageSourceIn) {
        return FLRSoundEvents.DOMESTIC_TRIBULL_HURT.get();
    }

    protected SoundEvent getDeathSound() {
        return FLRSoundEvents.DOMESTIC_TRIBULL_DEATH.get();
    }

    protected void playStepSound(BlockPos pos, BlockState blockIn) {
        this.playSound(SoundEvents.COW_STEP, 0.15F, 1.0F);
    }

    protected float getSoundVolume() {
        return 0.8F;
    }

    @Override
    public DomesticTribull getBreedOffspring(ServerLevel world, AgeableMob ageable) {
        return FLREntities.DOMESTIC_TRIBULL.get().create(world);
    }

    protected float getStandingEyeHeight(Pose poseIn, EntityDimensions sizeIn) {
        return this.isBaby() ? 0.5F : 1.0F;
    }

    @Override
    public void setupAnimationStates() {
        this.walkAnimationState.animateWhen(this.isAlive(), this.tickCount);
        this.idleAnimationState.animateWhen(this.isAlive(), this.tickCount);
    }
}