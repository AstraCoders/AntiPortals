package com.carmellium.antiportals.platform.services;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

/*
 * @author Lucasmellof, Lucas de Mello Freitas created on 3/26/25
 */
public interface ISettings {

	boolean isEndDisabled();
	boolean isEnderEyeDisabled();
	boolean isNetherDisabled();
	boolean isDimensionBlocked(String dimension);
	boolean shouldOPsBypassDimension();
	boolean isPortalCreationDisabled();

	default boolean isDimensionBlocked(ResourceKey<Level> dimension) {
		return isDimensionBlocked(dimension.identifier().toString());
	}
}
