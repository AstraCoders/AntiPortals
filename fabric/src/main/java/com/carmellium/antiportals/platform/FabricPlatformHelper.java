package com.carmellium.antiportals.platform;

import com.carmellium.antiportals.Antiportals;
import com.carmellium.antiportals.platform.services.IPlatformHelper;
import net.fabricmc.loader.api.FabricLoader;

public class FabricPlatformHelper implements IPlatformHelper {

	@Override
	public String getPlatformName() {
		return "Fabric";
	}

	@Override
	public boolean isModLoaded(String modId) {
		return FabricLoader.getInstance().isModLoaded(modId);
	}

	@Override
	public boolean isDevelopmentEnvironment() {
		return FabricLoader.getInstance().isDevelopmentEnvironment();
	}

	@Override
	public boolean isEndDisabled() {
		return Antiportals.CONFIG.antiEnd();
	}

	@Override
	public boolean isEnderEyeDisabled() {
		return Antiportals.CONFIG.antiEye();
	}

	@Override
	public boolean isNetherDisabled() {
		return Antiportals.CONFIG.antiNether();
	}

	@Override
	public boolean isDimensionBlocked(String dimension) {
		return Antiportals.CONFIG.blockedDimensions().contains(dimension);
	}

	@Override
	public boolean shouldOPsBypassDimension() {
		return Antiportals.CONFIG.shouldOPBypass();
	}

	@Override
	public boolean isPortalCreationDisabled() {
		return Antiportals.CONFIG.disablePortalCreation();
	}
}
