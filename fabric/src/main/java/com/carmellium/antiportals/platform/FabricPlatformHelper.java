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
	public boolean isEndEnabled() {
		return Antiportals.CONFIG.end.enabled();
	}

	@Override
	public boolean isEndTeleportDisabled() {
		return Antiportals.CONFIG.end.teleport();
	}

	@Override
	public boolean isEndPortalCreationDisabled() {
		return Antiportals.CONFIG.end.create_portal();
	}

	@Override
	public boolean isEnderEyeDisabled() {
		return Antiportals.CONFIG.end.disable_ender_eye();
	}

	@Override
	public boolean isNetherEnabled() {
		return Antiportals.CONFIG.nether.enabled();
	}

	@Override
	public boolean isNetherTeleportDisabled() {
		return Antiportals.CONFIG.nether.teleport();
	}

	@Override
	public boolean isNetherPortalCreationDisabled() {
		return Antiportals.CONFIG.nether.create_portal();
	}

	@Override
	public boolean isDimensionBlocked(String dimension) {
		return Antiportals.CONFIG.general.disabled_dimensions().contains(dimension);
	}

	@Override
	public boolean shouldOPsBypassDimension() {
		return Antiportals.CONFIG.general.should_op_bypass();
	}
}
