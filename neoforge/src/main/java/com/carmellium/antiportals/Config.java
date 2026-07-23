package com.carmellium.antiportals;

import net.neoforged.neoforge.common.ModConfigSpec;

import java.util.List;

/*
 * @author Lucasmellof, Lucas de Mello Freitas created on 3/26/25
 */
public class Config {
	private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
	public static final Config CONFIG = new Config(BUILDER);
	public static final ModConfigSpec SPEC = BUILDER.build();

	public final ModConfigSpec.BooleanValue netherEnabled;
	public final ModConfigSpec.BooleanValue netherTeleport;
	public final ModConfigSpec.BooleanValue netherCreatePortal;
	public final ModConfigSpec.BooleanValue endEnabled;
	public final ModConfigSpec.BooleanValue endTeleport;
	public final ModConfigSpec.BooleanValue endCreatePortal;
	public final ModConfigSpec.BooleanValue disableEnderEye;
	public final ModConfigSpec.BooleanValue shouldOPBypass;
	public final ModConfigSpec.ConfigValue<List<? extends String>> disabledDimensions;

	public Config(ModConfigSpec.Builder builder) {
		builder.translation("antiportals.configuration.nether").push("nether");
		this.netherEnabled = builder.comment("Change to 'true' if you want to activate this feature")
				.translation("antiportals.configuration.nether.enabled")
				.define("enabled", false);
		this.netherTeleport = builder.comment("Change to 'true' if you want to prevent the player from teleporting to the Nether")
				.translation("antiportals.configuration.nether.teleport")
				.define("teleport", false);
		this.netherCreatePortal = builder.comment("Change to 'true' if you want to prevent the player from creating a Nether Portal")
				.translation("antiportals.configuration.nether.create_portal")
				.define("create_portal", true);
		builder.pop();

		builder.translation("antiportals.configuration.end").push("end");
		this.endEnabled = builder.comment("Change to 'true' if you want to activate this feature")
				.translation("antiportals.configuration.end.enabled")
				.define("enabled", true);
		this.endTeleport = builder.comment("Change to 'true' if you want to prevent the player from teleporting to the End")
				.translation("antiportals.configuration.end.teleport")
				.define("teleport", false);
		this.endCreatePortal = builder.comment("Change to 'true' if you want to prevent the player from activating the End Portal")
				.translation("antiportals.configuration.end.create_portal")
				.define("create_portal", true);
		this.disableEnderEye = builder.comment("Change to 'true' if you want to prevent the player from throwing the Ender Eye in the air")
				.translation("antiportals.configuration.end.disable_ender_eye")
				.define("disable_ender_eye", false);
		builder.pop();

		builder.translation("antiportals.configuration.general").push("general");
		this.shouldOPBypass = builder.comment("Change to 'true' if you want OPs to bypass every feature")
				.translation("antiportals.configuration.general.should_op_bypass")
				.define("should_op_bypass", true);
		this.disabledDimensions = builder.comment("Disable teleportation to the following dimensions")
				.translation("antiportals.configuration.general.disabled_dimensions")
				.defineList("disabled_dimensions", List.of(), value -> value instanceof String);
		builder.pop();
	}
}
