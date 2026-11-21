package com.carmellium.antiportals.platform;

import com.carmellium.antiportals.ConfigModel;
import me.shedaniel.autoconfig.AutoConfig;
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
		return AutoConfig.getConfigHolder(ConfigModel.class).getConfig().end.enabled;
	}

	@Override
	public boolean isEndTeleportDisabled() {
		return AutoConfig.getConfigHolder(ConfigModel.class).getConfig().end.teleport;
	}

	@Override
	public boolean isEndPortalCreationDisabled() {
		return AutoConfig.getConfigHolder(ConfigModel.class).getConfig().end.create_portal;
	}

	@Override
	public boolean isEnderEyeDisabled() {
		return AutoConfig.getConfigHolder(ConfigModel.class).getConfig().end.disable_ender_eye;
	}

	@Override
	public boolean isNetherEnabled() {
		return AutoConfig.getConfigHolder(ConfigModel.class).getConfig().nether.enabled;
	}

	@Override
	public boolean isNetherTeleportDisabled() {
		return AutoConfig.getConfigHolder(ConfigModel.class).getConfig().nether.teleport;
	}

	@Override
	public boolean isNetherPortalCreationDisabled() {
		return AutoConfig.getConfigHolder(ConfigModel.class).getConfig().nether.create_portal;
	}

	@Override
	public boolean isDimensionBlocked(String dimension) {
		return AutoConfig.getConfigHolder(ConfigModel.class).getConfig().general.disabled_dimensions.contains(dimension);
	}

	@Override
	public boolean shouldOPsBypassDimension() {
		return AutoConfig.getConfigHolder(ConfigModel.class).getConfig().general.should_op_bypass;
	}
}
