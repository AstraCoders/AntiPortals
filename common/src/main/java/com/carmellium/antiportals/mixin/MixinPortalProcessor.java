package com.carmellium.antiportals.mixin;

import com.carmellium.antiportals.platform.Services;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.PortalProcessor;
import net.minecraft.world.level.portal.TeleportTransition;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;


/*
 * @author Lucasmellof, Lucas de Mello Freitas created on 04/01/2024
 */
@Mixin(PortalProcessor.class)
public abstract class MixinPortalProcessor {
	@Shadow
	public abstract TeleportTransition getPortalDestination(ServerLevel pLevel, Entity pEntity);

	@Inject(method = "processPortalTeleportation", at = @At("HEAD"), cancellable = true)
	private void processPortalTeleportation(ServerLevel pLevel, Entity pEntity, boolean pCanChangeDimensions, CallbackInfoReturnable<Boolean> cir) {
		var destination = getPortalDestination(pLevel, pEntity);
		if (destination == null || destination.newLevel() == null) {
			return;
		}

		// Check if OPs should bypass
		if (Services.PLATFORM.shouldBypass(pEntity)) {
			return;
		}

		var dimension = destination.newLevel().dimension();

		if (Services.PLATFORM.isTeleportationDisabled(dimension)) {
			cir.setReturnValue(false);
		}
	}
}
