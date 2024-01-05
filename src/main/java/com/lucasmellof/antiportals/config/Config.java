package com.lucasmellof.antiportals.config;

import net.minecraft.world.level.Level;
import net.minecraftforge.common.ForgeConfigSpec;

import java.util.List;

/*
 * @author Lucasmellof, Lucas de Mello Freitas created on 04/01/2024
 */
public class Config {
	private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
	public static final Config CONFIG = new Config(BUILDER);
	public static final ForgeConfigSpec spec = BUILDER.build();

	public final ForgeConfigSpec.ConfigValue<Boolean> antiNether;
	public final ForgeConfigSpec.ConfigValue<Boolean> antiEnd;
	public final ForgeConfigSpec.ConfigValue<Boolean> antiEye;

	public final ForgeConfigSpec.ConfigValue<List<String>> blockedDimensions;

	public final ForgeConfigSpec.ConfigValue<Boolean> shouldOPBypass;

	public Config(ForgeConfigSpec.Builder builder) {
		builder.push("Config");
		this.antiNether = builder
				                  .comment("Change to 'false' if you want to reactivate Nether Portals")
				                  .define("AntiNether", true);

		this.antiEnd = builder
				               .comment("Change to 'false' if you want to reactivate End Portals")
				               .define("AntiEnd", true);
		this.antiEye = builder
				               .comment("Change to 'true' if you want to disable Ender Eye to be thrown in the air")
				               .define("AntiEye", false);

		this.blockedDimensions = builder
				                         .comment("Add here the dimensions that you want to block. Example: 'minecraft:the_nether' or 'minecraft:the_end'")
				                         .define("BlockedDimensions", List.of("example:dimension"));

		this.shouldOPBypass = builder
				                      .comment("Change to 'true' if you want to OPs to bypass the mod")
				                      .define("ShouldOPBypass", false);


		builder.pop();
	}
}
