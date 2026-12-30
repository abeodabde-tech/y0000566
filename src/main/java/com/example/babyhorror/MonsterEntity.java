package com.example.babyhorror;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

/**
 * The transformed "monster" baby: multiple arms, 180-degree flip.
 * Fast chase AI and heavy melee attacks with knockback + screen shake.
 */
public class MonsterEntity extends Monster {
    public MonsterEntity(EntityType<? extends MonsterEntity> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
            .add(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE, 6.0)
            .add(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_KNOCKBACK, 1.2)
            .add(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED, 0.42)
            .add(net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH, 200.0);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new MeleeAttackGoal(this, 1.6, true));
        this.goalSelector.addGoal(1, new LookAtPlayerGoal(this, 32.0f, 90.0f));
        this.targetSelector.addGoal(0, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public boolean doHurtTarget(LivingEntity target) {
        boolean hit = super.doHurtTarget(target);
        if (hit && target instanceof net.minecraft.server.level.ServerPlayer sp) {
            // Punch: knockback + screen shake + damage.
            double dx = target.getX() - this.getX();
            double dz = target.getZ() - this.getZ();
            target.knockback(1.1, dx, dz);
            com.example.babyhorror.combat.ChaseCombat.punch(null, target);
        }
        return hit;
    }

    @Override
    public boolean canBreatheUnderwater() { return true; }
}
