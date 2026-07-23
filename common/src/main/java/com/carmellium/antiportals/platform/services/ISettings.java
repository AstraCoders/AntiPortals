package com.carmellium.antiportals.platform.services;

import net.minecraft.resources.ResourceKey;
import net.minecraft.server.permissions.Permissions;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

/*
 * @author Lucasmellof, Lucas de Mello Freitas created on 3/26/25
 */
public interface ISettings {

	boolean isEndEnabled();
	boolean isEndTeleportDisabled();
	boolean isEndPortalCreationDisabled();
	boolean isEnderEyeDisabled();
	boolean isNetherEnabled();
	boolean isNetherTeleportDisabled();
	boolean isNetherPortalCreationDisabled();
	boolean isDimensionBlocked(String dimension);
	boolean shouldOPsBypassDimension();

	default boolean isDimensionBlocked(ResourceKey<Level> dimension) {
		return isDimensionBlocked(dimension.identifier().toString());
	}

	default boolean isTeleportationDisabled(ResourceKey<Level> dimension) {
		if (isDimensionBlocked(dimension)) {
			return true;
		}
		if (Level.NETHER.equals(dimension)) {
			return isNetherEnabled() && isNetherTeleportDisabled();
		}
		if (Level.END.equals(dimension)) {
			return isEndEnabled() && isEndTeleportDisabled();
		}
		return false;
	}

	default boolean shouldBypass(Entity entity) {
		return shouldOPsBypassDimension()
				&& entity instanceof Player player
				&& player.permissions().hasPermission(Permissions.COMMANDS_OWNER);
	}
}
