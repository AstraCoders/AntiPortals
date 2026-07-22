package com.carmellium.antiportals.mixin;

import com.carmellium.antiportals.platform.Services;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.permissions.Permissions;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.PortalProcessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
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
		if (Services.PLATFORM.shouldOPsBypassDimension()
				&& pEntity instanceof Player player
				&& player.permissions().hasPermission(Permissions.COMMANDS_OWNER)) {
			return;
		}

		var dimension = destination.newLevel().dimension();

		// Check if this specific dimension is in the blocked list
		if (Services.PLATFORM.isDimensionBlocked(dimension)) {
			cir.setReturnValue(false);
			return;
		}

		// Check if Nether is disabled and target is the Nether
		if (Services.PLATFORM.isNetherDisabled() && dimension.equals(Level.NETHER)) {
			cir.setReturnValue(false);
			return;
		}

		// Check if End is disabled and target is the End
		if (Services.PLATFORM.isEndDisabled() && dimension.equals(Level.END)) {
			cir.setReturnValue(false);
		}
	}
}
