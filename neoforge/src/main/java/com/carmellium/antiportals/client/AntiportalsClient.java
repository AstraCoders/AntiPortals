package com.carmellium.antiportals.client;

import com.carmellium.antiportals.Constants;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = Constants.MOD_ID, dist = Dist.CLIENT)
public final class AntiportalsClient {
	public AntiportalsClient(ModContainer container) {
		container.registerExtensionPoint(
				IConfigScreenFactory.class,
				(modContainer, parent) -> new ConfigurationScreen(modContainer, parent)
		);
	}
}
