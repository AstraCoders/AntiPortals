package com.lucasmellof.antiportals.events;

import com.lucasmellof.antiportals.AntiPortals;
import com.lucasmellof.antiportals.config.Config;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.event.entity.EntityTravelToDimensionEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import java.util.stream.Stream;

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
		if (!Config.CONFIG.blockedDimensions.get().contains(event.getDimension().location().toString())) {
			return;
		}
		if (Config.CONFIG.shouldOPBypass.get() && event.getEntity().hasPermissions(4)) {
			return;
		}
		event.setCanceled(true);
	}
}
