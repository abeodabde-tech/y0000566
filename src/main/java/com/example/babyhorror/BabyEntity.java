package com.example.babyhorror;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/**
 * Baby entity with 4 growth stages:
 *   Stage 1: Crawling (slow, low hitbox)
 *   Stage 2: Walking (upright, moderate speed)
 *   Stage 3: Growing (larger, faster)
 *   Stage 4: Watchful (extended hold, very long duration)
 *
 * Growth is very slow. Diamond (in hand) used on baby skips a stage early
 * ("sheds its skin").
 */
public class BabyEntity extends Mob {
    private static final EntityDataAccessor<Integer> STAGE = SynchedEntityData.defineId(BabyEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> AGE_TICKS = SynchedEntityData.defineId(BabyEntity.class, EntityDataSerializers.INT);

    private static final int MAX_STAGE = 4;
    private static final float[] STAGE_HEIGHT = {0f, 0.6f, 1.2f, 1.5f, 1.8f};
    private static final float[] STAGE_WIDTH  = {0f, 0.4f, 0.6f, 0.7f, 0.8f};
    private static final double[] STAGE_SPEED  = {0, 0.18, 0.25, 0.28, 0.30};

    public BabyEntity(EntityType<? extends BabyEntity> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
            .add(Attributes.MAX_HEALTH, 40.0)
            .add(Attributes.MOVEMENT_SPEED, 0.20)
            .add(Attributes.ATTACK_DAMAGE, 2.0)
            .add(Attributes.ATTACK_KNOCKBACK, 0.3);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(STAGE, 1);
        this.entityData.define(AGE_TICKS, 0);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.2, true));
        this.goalSelector.addGoal(2, new WaterAvoidingRandomStrollGoal(this, getStageSpeed()));
        this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 12.0f));
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(0, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    // --- Growth API ---------------------------------------------------------

    public int getStage() { return this.entityData.get(STAGE); }

    public long getAgeTicks() { return this.entityData.get(AGE_TICKS); }

    public void setStage(int stage) {
        int clamped = Mth.clamp(stage, 1, MAX_STAGE);
        this.entityData.set(STAGE, clamped);
        this.refreshDimensions();
    }

    public void addAgeTicks(int ticks) {
        this.entityData.set(AGE_TICKS, this.entityData.get(AGE_TICKS) + ticks);
    }

    /** Called each tick to process natural growth. */
    public void tickGrowth() {
        if (this.level().isClientSide) return;
        int stage = getStage();
        if (stage >= MAX_STAGE) return;
        addAgeTicks(1);
        if (GrowthSystem.shouldAdvance(stage, getAgeTicks())) {
            grow();
        }
    }

    /** Natural or forced growth to next stage. */
    public void grow() {
        int stage = getStage();
        if (stage >= MAX_STAGE) return;
        setStage(stage + 1);
        this.entityData.set(AGE_TICKS, 0);
        this.level().playSound(null, this.getX(), this.getY(), this.getZ(),
            SoundEvents.ZOMBIE_INFECTED_CURE, SoundSource.HOSTILE, 1.0f, 0.8f);
        if (stage + 1 == 4) {
            // Stage 4 is the long "watchful" phase
            ChapterManager.showChapter3Title(
                (ServerPlayer) this.level().getNearestPlayer(this.getX(), this.getY(), this.getZ(), 50, p -> true));
        }
    }

    /** Skip stage using a diamond ("shed skin"). */
    public boolean trySkipStage(ServerPlayer player) {
        if (!GrowthSystem.canSkipWithDiamond(getStage())) return false;
        ItemStack held = player.getItemInHand(InteractionHand.MAIN_HAND);
        if (held.is(Items.DIAMOND)) {
            held.shrink(1);
            grow();
            player.displayClientMessage(net.minecraft.network.chat.Component.translatable("babyhorror.growth.skip"), true);
            return true;
        }
        return false;
    }

    // --- Dimensions / hitbox fixes -----------------------------------------

    @Override
    public void refreshDimensions() {
        int stage = getStage();
        this.setBoundingBox(this.getBoundingBox().setSize(STAGE_WIDTH[stage], STAGE_HEIGHT[stage]));
        this.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(STAGE_SPEED[stage]);
    }

    // --- Interactions -------------------------------------------------------

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (this.level() instanceof ServerLevel serverLevel && player instanceof ServerPlayer sp) {
            if (trySkipStage(sp)) return InteractionResult.SUCCESS;
        }
        return super.mobInteract(player, hand);
    }

    // --- Helpers ------------------------------------------------------------

    private double getStageSpeed() { return STAGE_SPEED[getStage()]; }

    @Override
    public MobType getMobType() { return MobType.UNDEFINED; }

    @Override
    public void aiStep() {
        super.aiStep();
        if (!this.level().isClientSide) tickGrowth();
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("BabyStage", getStage());
        tag.putInt("BabyAge", (int) getAgeTicks());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("BabyStage")) setStage(tag.getInt("BabyStage"));
        if (tag.contains("BabyAge")) this.entityData.set(AGE_TICKS, tag.getInt("BabyAge"));
    }

    @Override
    protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        if (getStage() == 4 && !ChapterManager.hasUsedElevator()) {
            // In Stage 4, the baby waits for the elevator trigger.
        }
    }
}
