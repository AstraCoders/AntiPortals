package com.carmellium.antiportals.mixin;

import com.carmellium.antiportals.platform.Services;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.portal.TeleportTransition;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ServerPlayer.class)
public class MixinServerPlayer {

	@Inject(method = "teleport", at = @At("HEAD"), cancellable = true)
	private void init(TeleportTransition transition, CallbackInfoReturnable<ServerPlayer> cir) {
		ServerPlayer player = (ServerPlayer) (Object) this;
		if (!Services.PLATFORM.shouldBypass(player)
				&& Services.PLATFORM.isTeleportationDisabled(transition.newLevel().dimension())) {
			cir.setReturnValue(null);
		}
	}
}
