package com.lucasmellof.antiportals.config;

import net.minecraftforge.common.ForgeConfigSpec;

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

	public final ForgeConfigSpec.ConfigValue<Boolean> disableTeleportationToNether;
	public final ForgeConfigSpec.ConfigValue<Boolean> disableTeleportationToEnd;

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

		this.disableTeleportationToNether = builder
				                                    .comment("Change to 'true' if you want to disable teleportation to Nether")
				                                    .define("DisableTeleportationToNether", false);

		this.disableTeleportationToEnd = builder
				                                 .comment("Change to 'true' if you want to disable teleportation to End")
				                                 .define("DisableTeleportationToEnd", false);
		builder.pop();
	}
}
