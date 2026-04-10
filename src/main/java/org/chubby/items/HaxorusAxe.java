package org.chubby.items;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.*;

public class HaxorusAxe extends AxeItem {

    public HaxorusAxe(ToolMaterial material,Settings settings) {
        super(material, settings);
    }

    @Override
    public boolean postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        boolean result = super.postHit(stack, target, attacker);
        if (!attacker.getWorld().isClient()) {

            // 20% — Wither I for 2s (40 ticks)
            if (attacker.getRandom().nextFloat() < 0.20f)
                target.addStatusEffect(new StatusEffectInstance(StatusEffects.WITHER, 40, 0, false, true, true));

            // Weakness I on crit (3s / 60 ticks)
            if (attacker instanceof PlayerEntity player) {
                boolean isCrit = player.fallDistance > 0.0F && !player.isOnGround()
                        && !player.isClimbing() && !player.isTouchingWater()
                        && !player.hasStatusEffect(StatusEffects.BLINDNESS) && !player.hasVehicle();
                if (isCrit)
                    target.addStatusEffect(new StatusEffectInstance(StatusEffects.WEAKNESS, 60, 0, false, true, true));
            }
        }
        return result;
    }
}