package com.carmellium.antiportals.client;

import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.fml.ModLoadingContext;

public final class ClientConfigScreen {
	private ClientConfigScreen() {
	}

	public static void register(ModLoadingContext context) {
		context.registerExtensionPoint(
				ConfigScreenHandler.ConfigScreenFactory.class,
				() -> new ConfigScreenHandler.ConfigScreenFactory(AntiPortalsConfigScreen::new)
		);
	}
}
