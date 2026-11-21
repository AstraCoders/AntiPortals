package com.carmellium.antiportals;


import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;

@Mod(Constants.MOD_ID)
public class Antiportals {

	public Antiportals(ModContainer container, IEventBus eventBus) {
		// This method is invoked by the NeoForge mod loader when it is ready
		// to load your mod. You can access NeoForge and Common code in this
		// project.

		// Use NeoForge to bootstrap the Common mod.
		Constants.LOG.info("Hello NeoForge world!");
		CommonClass.init();
		container.registerConfig(ModConfig.Type.LOCAL, Config.SPEC, "antiportals-common.toml");
	}
}
