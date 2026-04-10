package org.chubby;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.chubby.items.*;

public class ModItems {

    // Haxorus Axe — 8.0 base damage = Netherite axe (5) + Sharpness V (3)
    public static final HaxorusAxe HAXORUS_AXE = new HaxorusAxe(
            ToolMaterials.NETHERITE,
            new Item.Settings().maxDamage(1561)
    );

    public static final CeruledgeSword CERULEDGE_SWORD = new CeruledgeSword(
            ToolMaterials.NETHERITE,
            new Item.Settings().maxDamage(2031)
    );

    public static final VenusaurMace VENUSAUR_MACE = new VenusaurMace(
            new Item.Settings().maxDamage(1561)
    );

    public static final GardevoirBow GARDEVOIR_BOW = new GardevoirBow(
            new Item.Settings().maxDamage(400)
    );

    public static final CharizardCrossbow CHARIZARD_CROSSBOW = new CharizardCrossbow(
            new Item.Settings().maxDamage(465)
    );

    public static final RegistryKey<ItemGroup> CSW_GROUP_KEY = RegistryKey.of(
            Registries.ITEM_GROUP.getKey(),
            Identifier.of(CobblemonShowdownWeapons.MOD_ID, "csw_group")
    );

    public static final ItemGroup CSW_GROUP = FabricItemGroup.builder()
            .icon(() -> new ItemStack(HAXORUS_AXE))
            .displayName(Text.literal("Cobblemon Showdown Weapons"))
            .entries((ctx, entries) -> {
                entries.add(HAXORUS_AXE); entries.add(CERULEDGE_SWORD);
                entries.add(VENUSAUR_MACE); entries.add(GARDEVOIR_BOW);
                entries.add(CHARIZARD_CROSSBOW);
            }).build();

    public static void register() {
        Registry.register(Registries.ITEM, Identifier.of(CobblemonShowdownWeapons.MOD_ID, "haxorus_axe"),        HAXORUS_AXE);
        Registry.register(Registries.ITEM, Identifier.of(CobblemonShowdownWeapons.MOD_ID, "ceruledge_sword"),    CERULEDGE_SWORD);
        Registry.register(Registries.ITEM, Identifier.of(CobblemonShowdownWeapons.MOD_ID, "venusaur_mace"),      VENUSAUR_MACE);
        Registry.register(Registries.ITEM, Identifier.of(CobblemonShowdownWeapons.MOD_ID, "gardevoir_bow"),      GARDEVOIR_BOW);
        Registry.register(Registries.ITEM, Identifier.of(CobblemonShowdownWeapons.MOD_ID, "charizard_crossbow"), CHARIZARD_CROSSBOW);
        Registry.register(Registries.ITEM_GROUP, CSW_GROUP_KEY, CSW_GROUP);
    }
}