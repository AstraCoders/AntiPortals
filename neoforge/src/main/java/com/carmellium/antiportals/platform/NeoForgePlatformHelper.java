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
	public boolean isEndDisabled() {
		return Config.CONFIG.antiEnd.get();
	}

	@Override
	public boolean isEnderEyeDisabled() {
		return Config.CONFIG.antiEye.get();
	}

	@Override
	public boolean isNetherDisabled() {
		return Config.CONFIG.antiNether.get();
	}

	@Override
	public boolean isDimensionBlocked(String dimension) {
		return Config.CONFIG.blockedDimensions.get().contains(dimension);
	}

	@Override
	public boolean shouldOPsBypassDimension() {
		return Config.CONFIG.shouldOPBypass.get();
	}

	@Override
	public boolean isPortalCreationDisabled() {
		return Config.CONFIG.disablePortalCreation.get();
	}
}
