package com.carmellium.antiportals.platform;

import com.carmellium.antiportals.Config;
import com.carmellium.antiportals.platform.services.IPlatformHelper;
import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLLoader;

public class NeoForgePlatformHelper implements IPlatformHelper {

	@Override
	public String getPlatformName() {
		return "NeoForge";
	}

	@Override
	public boolean isModLoaded(String modId) {
		return ModList.get().isLoaded(modId);
	}

	@Override
	public boolean isDevelopmentEnvironment() {
		return !FMLLoader.getCurrent().isProduction();
	}

	@Override
	public boolean isEndEnabled() {
		return Config.CONFIG.endEnabled.get();
	}

	@Override
	public boolean isEndTeleportDisabled() {
		return Config.CONFIG.endTeleport.get();
	}

	@Override
	public boolean isEndPortalCreationDisabled() {
		return Config.CONFIG.endCreatePortal.get();
	}

	@Override
	public boolean isEnderEyeDisabled() {
		return Config.CONFIG.disableEnderEye.get();
	}

	@Override
	public boolean isNetherEnabled() {
		return Config.CONFIG.netherEnabled.get();
	}

	@Override
	public boolean isNetherTeleportDisabled() {
		return Config.CONFIG.netherTeleport.get();
	}

	@Override
	public boolean isNetherPortalCreationDisabled() {
		return Config.CONFIG.netherCreatePortal.get();
	}

	@Override
	public boolean isDimensionBlocked(String dimension) {
		return Config.CONFIG.disabledDimensions.get().contains(dimension);
	}

	@Override
	public boolean shouldOPsBypassDimension() {
		return Config.CONFIG.shouldOPBypass.get();
	}
}
