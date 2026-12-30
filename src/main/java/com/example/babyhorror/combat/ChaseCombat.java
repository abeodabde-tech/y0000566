package com.example.babyhorror.combat;

import com.example.babyhorror.BabyEntity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

/**
 * Chase + combat helper: punch knockback, screen shake trigger and damage.
 */
public final class ChaseCombat {
    private ChaseCombat() {}

    /** Applies a punch: knockback vector + damage + screen shake packet. */
    public static void punch(BabyEntity attacker, Player victim) {
        Vec3 dir = attacker.position().subtract(victim.position()).normalize();
        victim.knockback(0.9D, dir.x, dir.z);
        victim.hurt(victim.damageSources().mobAttack(attacker), 4.0F);
        if (victim instanceof ServerPlayer sp) {
            ScreenShake.trigger(sp, 12, 0.6F);
            sp.displayClientMessage(
                net.minecraft.network.chat.Component.translatable("babyhorror.hit"), true);
        }
    }
}
