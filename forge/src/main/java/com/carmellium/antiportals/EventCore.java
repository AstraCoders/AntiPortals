package com.carmellium.antiportals;

import com.carmellium.antiportals.platform.Services;
import net.minecraftforge.event.entity.EntityTravelToDimensionEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/*
 * @author Lucasmellof, Lucas de Mello Freitas created on 3/26/25
 */
@Mod.EventBusSubscriber(modid = Constants.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class EventCore {
	@SubscribeEvent
	static boolean onNetherPortal(BlockEvent.PortalSpawnEvent event) {
		return Services.PLATFORM.isNetherEnabled() && Services.PLATFORM.isNetherPortalCreationDisabled();
	}

	@SubscribeEvent
	static boolean onTeleport(EntityTravelToDimensionEvent event) {
		if (Services.PLATFORM.shouldBypass(event.getEntity())) {
			return false;
		}
		return Services.PLATFORM.isTeleportationDisabled(event.getDimension());
	}
}
