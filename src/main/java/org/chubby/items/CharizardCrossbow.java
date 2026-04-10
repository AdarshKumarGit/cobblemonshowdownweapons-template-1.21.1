package org.chubby.items;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ChargedProjectilesComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.*;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Hand;
import org.chubby.ModEntities;
import org.chubby.entity.CharizardArrowEntity;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class CharizardCrossbow extends CrossbowItem {

    public CharizardCrossbow(Settings settings) { super(settings); }

    @Override
    protected void shootAll(ServerWorld world, LivingEntity shooter, Hand hand, ItemStack stack,
                            List<ItemStack> projectiles, float speed, float divergence,
                            boolean critical, @Nullable LivingEntity target) {
        // Consume the charged component first
        ChargedProjectilesComponent charged = stack.get(DataComponentTypes.CHARGED_PROJECTILES);
        if (charged == null || charged.isEmpty()) return;
        stack.set(DataComponentTypes.CHARGED_PROJECTILES, ChargedProjectilesComponent.DEFAULT);

        // FIX: Use the owner-aware constructor so the arrow is attributed to the shooter correctly.
        // The bare (EntityType, World) constructor left owner null, causing no-damage / self-hit issues.
        CharizardArrowEntity arrow = new CharizardArrowEntity(world, shooter);
        arrow.setVelocity(shooter, shooter.getPitch(), shooter.getYaw(), 0.0F, speed, divergence);
        if (critical) arrow.setCritical(true);

        world.spawnEntity(arrow);
        stack.damage(1, shooter, LivingEntity.getSlotForHand(hand));
    }
}