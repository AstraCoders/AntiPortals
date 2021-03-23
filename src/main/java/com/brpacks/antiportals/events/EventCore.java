package com.brpacks.antiportals.events;

import com.brpacks.antiportals.AntiPortals;
import com.brpacks.antiportals.config.Config;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

/*
 * @author Lucasmellof, Lucas de Mello Freitas created on 23/03/2021
 */
public class EventCore {
    @SubscribeEvent
    public void onNetherPortal(BlockEvent.PortalSpawnEvent e) {
        if(Config.CONFIG.antiNether.get()) {
            AntiPortals.getInstance().getLogger().debug("Someone tried to spawn portal at " + e.getPos().toString());
            e.setCanceled(true);
        }
    }
}
