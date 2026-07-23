package com.carmellium.antiportals;

import io.wispforest.endec.annotations.Comment;
import io.wispforest.owo.config.annotation.Config;
import io.wispforest.owo.config.annotation.Modmenu;
import io.wispforest.owo.config.annotation.Nest;

import java.util.ArrayList;
import java.util.List;

/*
 * @author Lucasmellof, Lucas de Mello Freitas created on 3/26/25
 */
@Modmenu(modId = Constants.MOD_ID)
@Config(name = "antiportals-config", wrapperName = "AntiPortalsConfig")
public class ConfigModel {
	@Nest
	public Nether nether = new Nether();
	@Nest
	public End end = new End();
	@Nest
	public General general = new General();

	public static class Nether {
		public boolean enabled = false;
		public boolean teleport = false;
		public boolean create_portal = true;
	}

	public static class End {
		public boolean enabled = true;
		public boolean teleport = false;
		public boolean create_portal = true;
		public boolean disable_ender_eye = false;
	}

	public static class General {
		public boolean should_op_bypass = true;
		@Comment(comment = "Disable teleportation to the following dimensions")
		public List<String> disabled_dimensions = new ArrayList<>();
	}
}
