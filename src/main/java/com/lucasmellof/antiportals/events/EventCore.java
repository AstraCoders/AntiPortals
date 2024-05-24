package com.lucasmellof.antiportals.events;

import com.lucasmellof.antiportals.AntiPortals;
import com.lucasmellof.antiportals.config.Config;
import net.minecraftforge.event.entity.EntityTravelToDimensionEvent;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

/*
 * @author Lucasmellof, Lucas de Mello Freitas created on 23/03/2021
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
        if (!Config.CONFIG.blockedDimensions.get().contains(event.getDimension().getLocation().toString())) {
            return;
        }
        if (Config.CONFIG.shouldOPBypass.get() && event.getEntity().hasPermissionLevel(4)) {
            return;
        }
        event.setCanceled(true);
    }
}
