package org.chubby;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CobblemonShowdownWeapons implements ModInitializer {
	public static final String MOD_ID = "csw";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModEntities.register(); // must come before items
		ModItems.register();
		LOGGER.info("[CSW] Cobblemon Showdown Weapons loaded.");
	}
}