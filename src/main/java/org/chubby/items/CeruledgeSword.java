package org.chubby.items;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.*;

public class CeruledgeSword extends SwordItem {

    public CeruledgeSword(ToolMaterial material,Settings settings) {
        super(material,settings);
    }

    @Override
    public boolean postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        boolean result = super.postHit(stack, target, attacker);
        if (!attacker.getWorld().isClient()) {
            target.setOnFireFor(4); // Fire Aspect II equivalent

            // 15% — Wither I for 1.5s (30 ticks)
            if (attacker.getRandom().nextFloat() < 0.15f)
                target.addStatusEffect(new StatusEffectInstance(StatusEffects.WITHER, 30, 0, false, true, true));

            // On kill — Regen I for 3s (60 ticks). postHit fires after damage is applied.
            if (target.isDead() || target.getHealth() <= 0.0f)
                attacker.addStatusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 60, 0, false, true, true));
        }
        return result;
    }
}