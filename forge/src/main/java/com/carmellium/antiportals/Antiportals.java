package com.carmellium.antiportals;

import com.carmellium.antiportals.client.ClientConfigScreen;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;

@Mod(Constants.MOD_ID)
public class Antiportals {

	public Antiportals(FMLJavaModLoadingContext context) {
		context.registerConfig(ModConfig.Type.COMMON, Config.spec);
		if (FMLEnvironment.dist == Dist.CLIENT) {
			ClientConfigScreen.register(context);
		}
		// This method is invoked by the Forge mod loader when it is ready
		// to load your mod. You can access Forge and Common code in this
		// project.

		// Use Forge to bootstrap the Common mod.
		Constants.LOG.info("Hello Forge world!");
		CommonClass.init();

	}
}
