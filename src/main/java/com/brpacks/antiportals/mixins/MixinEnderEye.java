package com.brpacks.antiportals.mixins;

import com.brpacks.antiportals.AntiPortals;
import com.brpacks.antiportals.config.Config;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.EnderEyeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUseContext;
import net.minecraft.util.ActionResult;
import net.minecraft.util.ActionResultType;
import net.minecraft.util.Hand;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/*
 * @author Lucasmellof, Lucas de Mello Freitas created on 23/03/2021
 */
@Mixin(EnderEyeItem.class)
public class MixinEnderEye {
    @Inject(method = "onItemUse", at = @At(value = "HEAD", remap = false), cancellable = true)
    public void onItemUse(ItemUseContext context, CallbackInfoReturnable<ActionResultType> cir) {
        if(Config.CONFIG.antiEnd.get()) {
            AntiPortals.getInstance().getLogger().debug("Someone tried to create end portal at " + context.getPos().toString());
            cir.setReturnValue(ActionResultType.PASS);
        }
    }
    @Inject(method = "onItemRightClick", at = @At(value = "HEAD", remap = false), cancellable = true)
    public void onItemUse(World worldIn, PlayerEntity playerIn, Hand handIn, CallbackInfoReturnable<ActionResult<ItemStack>> cir) {
        ItemStack itemstack = playerIn.getHeldItem(handIn);
        if(Config.CONFIG.antiEye.get()) {
            AntiPortals.getInstance().getLogger().debug("Someone tried to use ender eye in " + playerIn.getPosition().toString());
            cir.setReturnValue(ActionResult.resultPass(itemstack));
        }
    }

}
