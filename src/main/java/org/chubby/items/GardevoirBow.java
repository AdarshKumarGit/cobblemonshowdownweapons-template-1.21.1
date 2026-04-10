package org.chubby.items;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.item.*;
import net.minecraft.sound.*;
import net.minecraft.world.World;

public class GardevoirBow extends BowItem {

    public GardevoirBow(Settings settings) { super(settings); }

    @Override
    public void onStoppedUsing(ItemStack stack, World world, LivingEntity user, int remainingUseTicks) {
        if (!(user instanceof PlayerEntity player)) return;
        float pull = BowItem.getPullProgress(getMaxUseTime(stack, user) - remainingUseTicks);
        if (pull < 0.1f || world.isClient()) return;

        ItemStack arrowStack = player.getProjectileType(stack);
        boolean creative = player.getAbilities().creativeMode;
        if (arrowStack.isEmpty() && !creative) return;

        // FIX: Use the proper constructor — sets owner, position (eye height), and arrow item automatically.
        // EntityType.ARROW.create(world) returned a @Nullable with no owner/position, causing NPE + wrong spawn point.
        ArrowEntity arrow = new ArrowEntity(world, player, arrowStack, stack);
        arrow.setVelocity(player, player.getPitch(), player.getYaw(), 0.0F, pull * 3.0F, 1.0F);

        if (pull >= 1.0f) {
            arrow.setCritical(true);
            arrow.addEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 40, 1, false, true, true)); // Slowness II 2s
        } else {
            arrow.addEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 60, 0, false, true, true)); // Slowness I 3s
        }

        // 10% — Levitation I 0.5s
        if (world.getRandom().nextFloat() < 0.10f)
            arrow.addEffect(new StatusEffectInstance(StatusEffects.LEVITATION, 10, 0, false, true, true));

        world.spawnEntity(arrow);
        world.playSound(null, player.getX(), player.getY(), player.getZ(),
                SoundEvents.ENTITY_ARROW_SHOOT, SoundCategory.PLAYERS,
                1.0F, 1.0F / (world.getRandom().nextFloat() * 0.4F + 1.2F) + pull * 0.5F);

        if (!creative) { arrowStack.decrement(1); if (arrowStack.isEmpty()) player.getInventory().removeOne(arrowStack); }
        stack.damage(1, player, LivingEntity.getSlotForHand(user.getActiveHand()));
    }
}