package com.carmellium.antiportals;

import com.carmellium.antiportals.platform.Services;
import net.minecraft.server.permissions.Permissions;
import net.minecraft.world.entity.player.Player;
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
	static boolean onNetherPortal(BlockEvent.PortalSpawnEvent e) {
		return Services.PLATFORM.isNetherDisabled();
	}

	@SubscribeEvent
	static boolean onTeleport(EntityTravelToDimensionEvent event) {
		if (Config.CONFIG.shouldOPBypass.get()
				&& event.getEntity() instanceof Player player
				&& player.permissions().hasPermission(Permissions.COMMANDS_OWNER)) {
			return false;
		}
		return Config.CONFIG.blockedDimensions.get().contains(event.getDimension().identifier().toString());
	}
}
