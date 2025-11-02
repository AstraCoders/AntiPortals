package com.carmellium.antiportals;

import com.carmellium.antiportals.platform.Services;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityTravelToDimensionEvent;
import net.neoforged.neoforge.event.level.BlockEvent;

/*
 * @author Lucasmellof, Lucas de Mello Freitas created on 3/26/25
 */
@EventBusSubscriber(modid = Constants.MOD_ID, bus = EventBusSubscriber.Bus.GAME)
public class EventCore {
	@SubscribeEvent
	static void onNetherPortal(BlockEvent.PortalSpawnEvent e) {
		if (!Services.PLATFORM.isNetherDisabled()) {
			return;
		}
		e.setCanceled(true);
	}

	@SubscribeEvent
	static void onTeleport(EntityTravelToDimensionEvent event) {
		if (Config.CONFIG.shouldOPBypass.get() && event.getEntity().hasPermissions(4)) {
			return;
		}
		if (!Config.CONFIG.blockedDimensions.get().contains(event.getDimension().location().toString())) {
			return;
		}
		event.setCanceled(true);
	}
}
