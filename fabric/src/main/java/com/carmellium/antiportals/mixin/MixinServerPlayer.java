package com.carmellium.antiportals.mixin;

import com.carmellium.antiportals.Constants;
import com.carmellium.antiportals.platform.Services;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.portal.DimensionTransition;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ServerPlayer.class)
public class MixinServerPlayer {

	@Inject(method = "changeDimension",at = @At("HEAD"), cancellable = true)
	private void init(DimensionTransition transition, CallbackInfoReturnable<Entity> cir) {
		if (Services.PLATFORM.isDimensionBlocked(transition.newLevel().dimension())) {
			cir.setReturnValue(null);
		}
	}
}
