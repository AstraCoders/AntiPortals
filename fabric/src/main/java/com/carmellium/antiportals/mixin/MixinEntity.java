package com.carmellium.antiportals.mixin;

import com.carmellium.antiportals.platform.Services;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.portal.TeleportTransition;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public class MixinEntity {

	@Inject(method = "teleport", at = @At("HEAD"), cancellable = true)
	private void init(TeleportTransition transition, CallbackInfoReturnable<Entity> cir) {
		Entity entity = (Entity) (Object) this;
		if (!Services.PLATFORM.shouldBypass(entity)
				&& Services.PLATFORM.isTeleportationDisabled(transition.newLevel().dimension())) {
			cir.setReturnValue(null);
		}
	}
}
