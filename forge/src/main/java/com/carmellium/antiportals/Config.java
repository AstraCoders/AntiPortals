package com.carmellium.antiportals;

import net.minecraftforge.common.ForgeConfigSpec;

import java.util.List;

/*
 * @author Lucasmellof, Lucas de Mello Freitas created on 3/26/25
 */
public class Config {
	private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
	public static final Config CONFIG = new Config(BUILDER);
	public static final ForgeConfigSpec spec = BUILDER.build();

	public final ForgeConfigSpec.BooleanValue antiNether;
	public final ForgeConfigSpec.BooleanValue antiEnd;
	public final ForgeConfigSpec.BooleanValue antiEye;

	public final ForgeConfigSpec.ConfigValue<List<? extends String>> blockedDimensions;

	public final ForgeConfigSpec.BooleanValue shouldOPBypass;
	public final ForgeConfigSpec.BooleanValue disablePortalCreation;

	public Config(ForgeConfigSpec.Builder builder) {
		builder.push("Config");
		this.antiNether = builder
								  .comment("Change to 'false' if you want to reactivate Nether Portals")
								  .define("AntiNether", true);


		this.disablePortalCreation = builder
											 .comment("Change to 'true' if you want to disable the creation of portals")
											 .define("DisablePortalCreation", false);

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
		builder.pop();
	}
}
