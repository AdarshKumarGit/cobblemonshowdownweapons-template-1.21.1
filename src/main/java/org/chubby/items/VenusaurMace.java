package org.chubby.items;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.AreaEffectCloudEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.*;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.particle.ParticleTypes;

import java.util.Objects;

public class VenusaurMace extends MaceItem {

    private static final String HIT_COUNT_KEY = "csw_hit_count";

    public VenusaurMace(Settings settings) {
        super(settings);
    }

    @Override
    public boolean postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        boolean result = super.postHit(stack, target, attacker);
        if (!attacker.getWorld().isClient()) {

            // 25% — Poison I for 4s (80 ticks)
            if (attacker.getRandom().nextFloat() < 0.25f)
                target.addStatusEffect(new StatusEffectInstance(StatusEffects.POISON, 80, 0, false, true, true));

            // Poison cloud every 4th hit (tracked in NBT)
            stack.set(DataComponentTypes.CUSTOM_DATA, NbtComponent.of(new NbtCompound()));
            int hits = Objects.requireNonNull(stack.get(DataComponentTypes.CUSTOM_DATA)).copyNbt().getInt(HIT_COUNT_KEY) + 1;
            Objects.requireNonNull(stack.get(DataComponentTypes.CUSTOM_DATA)).copyNbt().putInt(HIT_COUNT_KEY, hits);
            if (hits % 4 == 0) spawnPoisonCloud(target);
        }
        return result;
    }

    private void spawnPoisonCloud(LivingEntity target) {
        AreaEffectCloudEntity cloud = new AreaEffectCloudEntity(
                target.getWorld(), target.getX(), target.getY(), target.getZ());
        cloud.setRadius(2.0f);
        cloud.setRadiusOnUse(-0.1f);
        cloud.setWaitTime(0);
        cloud.setDuration(60); // 3s
        cloud.setRadiusGrowth(-cloud.getRadius() / (float) cloud.getDuration());
        cloud.addEffect(new StatusEffectInstance(StatusEffects.POISON, 80, 0));
        cloud.setParticleType(ParticleTypes.EFFECT);
        target.getWorld().spawnEntity(cloud);
    }
}