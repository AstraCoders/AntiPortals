package com.carmellium.antiportals;

import io.wispforest.owo.config.Option;
import io.wispforest.owo.config.annotation.Config;
import io.wispforest.owo.config.annotation.Modmenu;
import io.wispforest.owo.config.annotation.Sync;

import java.util.Arrays;
import java.util.List;

/*
 * @author Lucasmellof, Lucas de Mello Freitas created on 3/26/25
 */
@Modmenu(modId = Constants.MOD_ID)
@Config(name = "antiportals-config", wrapperName = "AntiPortalsConfig")
public class ConfigModel {
	public boolean antiNether = true;
	public boolean antiNetherPortal = false;
	public boolean antiEnd = true;
	public boolean antiEye = false;
	public List<String> blockedDimensions = Arrays.asList("example:dimension");
	public boolean shouldOPBypass = false;
	public boolean disableEndRemasteredEye = false;

	public boolean isAntiNether() {
		return antiNether;
	}

	public boolean isAntiNetherPortal() {
		return antiNetherPortal;
	}

	public boolean isAntiEnd() {
		return antiEnd;
	}

	public boolean isAntiEye() {
		return antiEye;
	}

	public List<String> getBlockedDimensions() {
		return blockedDimensions;
	}

	public boolean isShouldOPBypass() {
		return shouldOPBypass;
	}

	public boolean isDisableEndRemasteredEye() {
		return disableEndRemasteredEye;
	}
}
