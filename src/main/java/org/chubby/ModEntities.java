package org.chubby;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import org.chubby.entity.CharizardArrowEntity;

public class ModEntities {

    public static final EntityType<CharizardArrowEntity> CHARIZARD_ARROW = Registry.register(
            Registries.ENTITY_TYPE,
            Identifier.of(CobblemonShowdownWeapons.MOD_ID, "charizard_arrow"),
            FabricEntityTypeBuilder.<CharizardArrowEntity>create(SpawnGroup.MISC, CharizardArrowEntity::new)
                    .dimensions(EntityDimensions.fixed(0.5F, 0.5F))
                    .trackRangeBlocks(64)
                    .trackedUpdateRate(20)
                    .build()
    );

    public static void register() {
        CobblemonShowdownWeapons.LOGGER.info("[CSW] Registered entities.");
    }
}