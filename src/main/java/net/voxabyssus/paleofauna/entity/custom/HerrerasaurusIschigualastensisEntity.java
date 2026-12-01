package net.voxabyssus.paleofauna.entity.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.voxabyssus.paleofauna.entity.ModEntities;
import net.voxabyssus.paleofauna.entity.client.animators.HerrerasaurusIschigualastensisAnimator;

public class HerrerasaurusIschigualastensisEntity extends Animal {

    private static final EntityDataAccessor<Boolean> IS_MALE =
            SynchedEntityData.defineId(HerrerasaurusIschigualastensisEntity.class, EntityDataSerializers.BOOLEAN);

    public HerrerasaurusIschigualastensisEntity(EntityType<? extends Animal> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);

        if (!pLevel.isClientSide()) {
            this.setMale(this.random.nextBoolean());
        }
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Animal.createLivingAttributes()
                .add(Attributes.MAX_HEALTH, 16D)
                .add(Attributes.FOLLOW_RANGE, 16D)
                .add(Attributes.MOVEMENT_SPEED, 0.25D);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new PanicGoal(this, 1.4D));
        this.goalSelector.addGoal(2, new BreedGoal(this, 1.0D));
        this.goalSelector.addGoal(3, new FollowParentGoal(this, 1.1D));
        this.goalSelector.addGoal(4, new RandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(5, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(6, new RandomLookAroundGoal(this));
    }

    @Override
    protected void updateWalkAnimation(float pPartialTick) {
        float f;
        if (this.getPose() == Pose.STANDING) {
            f = Math.min(pPartialTick * 6F, 1f);
        } else {
            f = 0f;
        }

        this.walkAnimation.update(f, 0.2f);
    }

    private boolean isMoreThanOneBlockAboveGround() {
        for (int i = 1; i <= 2; i++) {
            BlockPos checkPos = this.blockPosition().below(i);
            if (!this.level().getBlockState(checkPos).getCollisionShape(this.level(), checkPos).isEmpty()) {
                double groundY = checkPos.getY() + this.level().getBlockState(checkPos)
                        .getCollisionShape(this.level(), checkPos).max(Direction.Axis.Y);
                return (this.getY() - groundY) > 1.0D;
            }
        }
        return true;
    }

    @Override
    public void tick() {
        super.tick();

        if (!this.level().isClientSide()) {
            double speedSqr = this.getDeltaMovement().horizontalDistanceSqr();
            boolean swimmingInDeepWater = this.isInWater() && this.isMoreThanOneBlockAboveGround();

            if (this.isSprinting() || speedSqr > 0.04) {
                HerrerasaurusIschigualastensisAnimator.RUN.sendForEntity(this);
            } else if (speedSqr > 1.0E-4) {
                HerrerasaurusIschigualastensisAnimator.WALK.sendForEntity(this);
            } else {
                HerrerasaurusIschigualastensisAnimator.IDLE.sendForEntity(this);
            }

            if (swimmingInDeepWater) {
                HerrerasaurusIschigualastensisAnimator.SWIM.sendForEntity(this);
            }
        }
    }

    @Override
    public AgeableMob getBreedOffspring(ServerLevel pLevel, AgeableMob pOtherParent) {
        return ModEntities.HERRERASAURUS_ISCHIGUALASTENSIS.get().create(pLevel);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(IS_MALE, true);
    }

    public boolean isMale() {
        return this.entityData.get(IS_MALE);
    }

    public void setMale(boolean male) {
        this.entityData.set(IS_MALE, male);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag pCompound) {
        super.addAdditionalSaveData(pCompound);

        pCompound.putBoolean("IsMale", this.isMale());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag pCompound) {
        super.readAdditionalSaveData(pCompound);

        if (pCompound.contains("IsMale")) {
            this.setMale(pCompound.getBoolean("IsMale"));
        }
    }
}
