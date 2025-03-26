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

	public final ModConfigSpec.BooleanValue antiNether;
	public final ModConfigSpec.BooleanValue antiNetherPortal;
	public final ModConfigSpec.BooleanValue antiEnd;
	public final ModConfigSpec.BooleanValue antiEye;

	public final ModConfigSpec.ConfigValue<List<? extends String>> blockedDimensions;

	public final ModConfigSpec.BooleanValue shouldOPBypass;
	public final ModConfigSpec.BooleanValue disableEndRemasteredEye;

	public Config(ModConfigSpec.Builder builder) {
		builder.push("Config");
		this.antiNether = builder
								  .comment("Change to 'false' if you want to reactivate Nether Portals")
								  .define("AntiNether", true);

		this.antiNetherPortal = builder
										.comment("Change to 'true' if you want to disable Nether Portals to be created")
										.define("AntiNetherPortal", false);

		this.antiEnd = builder
							   .comment("Change to 'false' if you want to reactivate End Portals")
							   .define("AntiEnd", true);
		this.antiEye = builder
							   .comment("Change to 'true' if you want to disable Ender Eye to be thrown in the air")
							   .define("AntiEye", false);

		this.blockedDimensions = builder
										 .comment("Add here the dimensions that you want to block. Example: 'minecraft:the_nether' or 'minecraft:the_end'")
										 .defineList("BlockedDimensions", List.of("example:dimension"), o -> o instanceof String);

		this.shouldOPBypass = builder
									  .comment("Change to 'true' if you want to OPs to bypass the mod")
									  .define("ShouldOPBypass", false);

		this.disableEndRemasteredEye = builder
											   .comment("Change to 'true' if you want to disable the End Remastered Eye")
											   .define("DisableEndRemasteredEye", false);
		builder.pop();
	}
}
