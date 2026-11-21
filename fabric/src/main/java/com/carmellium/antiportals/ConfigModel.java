package com.carmellium.antiportals;

import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;
import me.shedaniel.autoconfig.annotation.ConfigEntry;

import java.util.ArrayList;
import java.util.List;

/*
 * @author Lucasmellof, Lucas de Mello Freitas created on 3/26/25
 */
@Config(name = "antiportals-config")
public class ConfigModel implements ConfigData {
	@ConfigEntry.Gui.CollapsibleObject
	public Nether nether = new Nether();
	@ConfigEntry.Gui.CollapsibleObject
	public End end = new End();
	@ConfigEntry.Gui.CollapsibleObject
	public General general = new General();

	public static class Nether {
		@ConfigEntry.Gui.Tooltip
		public boolean enabled = false;
		@ConfigEntry.Gui.Tooltip
		public boolean teleport = false;
		@ConfigEntry.Gui.Tooltip
		public boolean create_portal = true;
	}

	public static class End {
		@ConfigEntry.Gui.Tooltip
		public boolean enabled = true;
		@ConfigEntry.Gui.Tooltip
		public boolean teleport = false;
		@ConfigEntry.Gui.Tooltip
		public boolean create_portal = true;
		@ConfigEntry.Gui.Tooltip
		public boolean disable_ender_eye = false;
	}

	public static class General {
		@ConfigEntry.Gui.Tooltip
		public boolean should_op_bypass = true;
		@ConfigEntry.Gui.Tooltip
		public List<String> disabled_dimensions = new ArrayList<>();
	}
}
