package com.lucasmellof.antiportals.mixins.mods.enderm;

import com.lucasmellof.antiportals.config.Config;
import com.teamremastered.endrem.items.EREnderEye;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.context.UseOnContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/*
 * @author Lucasmellof, Lucas de Mello Freitas created on 05/01/2024
 */
@Mixin(EREnderEye.class)
public class MixinEREnderEye {
	@Inject(method = "useOn", at = @At("HEAD"), cancellable = true)
	public void onUse(UseOnContext itemUse, CallbackInfoReturnable<InteractionResult> cir) {
		if (Config.CONFIG.disableEndRemasteredEye.get()) {
			cir.setReturnValue(InteractionResult.PASS);
		}
	}
}
