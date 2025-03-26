package com.carmellium.antiportals;

import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;

@Mod(Constants.MOD_ID)
public class Antiportals {

	public Antiportals() {
		ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.spec);
		// This method is invoked by the Forge mod loader when it is ready
		// to load your mod. You can access Forge and Common code in this
		// project.

		// Use Forge to bootstrap the Common mod.
		Constants.LOG.info("Hello Forge world!");
		CommonClass.init();

	}
}
