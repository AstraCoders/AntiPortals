package com.carmellium.antiportals;

import com.carmellium.antiportals.platform.Services;
import net.minecraftforge.event.entity.EntityTravelToDimensionEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/*
 * @author Lucasmellof, Lucas de Mello Freitas created on 3/26/25
 */
@Mod.EventBusSubscriber(modid = Constants.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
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
