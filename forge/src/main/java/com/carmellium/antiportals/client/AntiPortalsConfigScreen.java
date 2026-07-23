package com.carmellium.antiportals.client;

import com.carmellium.antiportals.Config;
import net.minecraft.client.Minecraft;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.OptionsSubScreen;
import net.minecraft.network.chat.Component;

import java.util.Arrays;
import java.util.List;

public final class AntiPortalsConfigScreen extends OptionsSubScreen {
	private static final String PREFIX = "antiportals.configuration.";

	public AntiPortalsConfigScreen(Minecraft minecraft, Screen parent) {
		super(parent, minecraft.options, Component.translatable(PREFIX + "title"));
	}

	@Override
	protected void addOptions() {
		this.list.addHeader(Component.translatable(PREFIX + "nether"));
		this.list.addSmall(
				booleanOption("nether.enabled", Config.CONFIG.netherEnabled.get(), Config.CONFIG.netherEnabled::set),
				booleanOption("nether.teleport", Config.CONFIG.netherTeleport.get(), Config.CONFIG.netherTeleport::set),
				booleanOption("nether.create_portal", Config.CONFIG.netherCreatePortal.get(), Config.CONFIG.netherCreatePortal::set)
		);

		this.list.addHeader(Component.translatable(PREFIX + "end"));
		this.list.addSmall(
				booleanOption("end.enabled", Config.CONFIG.endEnabled.get(), Config.CONFIG.endEnabled::set),
				booleanOption("end.teleport", Config.CONFIG.endTeleport.get(), Config.CONFIG.endTeleport::set),
				booleanOption("end.create_portal", Config.CONFIG.endCreatePortal.get(), Config.CONFIG.endCreatePortal::set),
				booleanOption("end.disable_ender_eye", Config.CONFIG.disableEnderEye.get(), Config.CONFIG.disableEnderEye::set)
		);

		this.list.addHeader(Component.translatable(PREFIX + "general"));
		this.list.addBig(booleanOption(
				"general.should_op_bypass",
				Config.CONFIG.shouldOPBypass.get(),
				Config.CONFIG.shouldOPBypass::set
		));
		this.list.addHeader(Component.translatable(PREFIX + "general.disabled_dimensions"));

		EditBox dimensions = new EditBox(
				this.font,
				310,
				20,
				Component.translatable(PREFIX + "general.disabled_dimensions")
		);
		dimensions.setMaxLength(2048);
		dimensions.setValue(String.join(", ", Config.CONFIG.disabledDimensions.get()));
		dimensions.setHint(Component.translatable(PREFIX + "general.disabled_dimensions.hint"));
		dimensions.setTooltip(Tooltip.create(Component.translatable(PREFIX + "general.disabled_dimensions.tooltip")));
		dimensions.setResponder(value -> Config.CONFIG.disabledDimensions.set(parseDimensions(value)));
		this.list.addSmall(dimensions, null);
	}

	private static OptionInstance<Boolean> booleanOption(
			String path,
			boolean initialValue,
			java.util.function.Consumer<Boolean> setter
	) {
		String key = PREFIX + path;
		return OptionInstance.createBoolean(
				key,
				OptionInstance.cachedConstantTooltip(Component.translatable(key + ".tooltip")),
				initialValue,
				setter::accept
		);
	}

	private static List<? extends String> parseDimensions(String value) {
		if (value.isBlank()) {
			return List.of();
		}
		return Arrays.stream(value.split(","))
				.map(String::trim)
				.filter(entry -> !entry.isEmpty())
				.distinct()
				.toList();
	}

	@Override
	public void onClose() {
		Config.spec.save();
		super.onClose();
	}
}
