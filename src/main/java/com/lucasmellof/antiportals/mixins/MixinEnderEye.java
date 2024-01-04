package com.lucasmellof.antiportals.mixins;

import com.lucasmellof.antiportals.AntiPortals;
import com.lucasmellof.antiportals.config.Config;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.EnderEyeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/*
 * @author Lucasmellof, Lucas de Mello Freitas created on 04/01/2024
 */
@Mixin(EnderEyeItem.class)
public class MixinEnderEye {
	@Inject(method = "useOn", at = @At(value = "HEAD", remap = false), cancellable = true)
	public void onItemUse(UseOnContext context, CallbackInfoReturnable<InteractionResult> cir) {
		if(Config.CONFIG.antiEnd.get()) {
			AntiPortals.LOGGER.debug("Someone tried to create end portal at " + context.getClickedPos());
			cir.setReturnValue(InteractionResult.PASS);
		}
	}
	@Inject(method = "use", at = @At(value = "HEAD", remap = false), cancellable = true)
	public void onItemUse(Level worldIn, Player playerIn, InteractionHand handIn, CallbackInfoReturnable<InteractionResultHolder<ItemStack>> cir) {
		ItemStack itemstack = playerIn.getItemInHand(handIn);
		if(Config.CONFIG.antiEye.get()) {
			AntiPortals.LOGGER.debug("Someone tried to use ender eye in " + playerIn.position());
			cir.setReturnValue(InteractionResultHolder.pass(itemstack));
		}


	}
}
