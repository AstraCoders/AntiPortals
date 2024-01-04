package com.lucasmellof.antiportals.events;

import com.lucasmellof.antiportals.AntiPortals;
import com.lucasmellof.antiportals.config.Config;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.entity.EntityTravelToDimensionEvent;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

/*
 * @author Lucasmellof, Lucas de Mello Freitas created on 04/01/2024
 */
public class EventCore {
	@SubscribeEvent
	public void onNetherPortal(BlockEvent.PortalSpawnEvent e) {
		if (Config.CONFIG.antiNether.get()) {
			AntiPortals.LOGGER.debug("Someone tried to spawn portal at " + e.getPos().toString());
			e.setCanceled(true);
		}
	}

	@SubscribeEvent
	public void onTeleport(EntityTravelToDimensionEvent event) {
		if (Config.CONFIG.disableTeleportationToNether.get() && event.getDimension().equals(Level.NETHER)) {
			AntiPortals.LOGGER.debug("Someone tried to teleport to Nether");
			event.setCanceled(true);
		}
		if (Config.CONFIG.disableTeleportationToEnd.get() && event.getDimension().equals(Level.END)) {
			AntiPortals.LOGGER.debug("Someone tried to teleport to End");
			event.setCanceled(true);
		}
	}
}
