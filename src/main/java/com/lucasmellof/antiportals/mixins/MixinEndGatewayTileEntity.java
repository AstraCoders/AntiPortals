package com.lucasmellof.antiportals.mixins;

import com.lucasmellof.antiportals.config.Config;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.EndGatewayTileEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/*
 * @author Lucasmellof, Lucas de Mello Freitas created on 23/03/2021
 */
@Mixin(EndGatewayTileEntity.class)
public class MixinEndGatewayTileEntity {
    @Inject(method = "teleportEntity", at = @At(value = "HEAD", remap = false), cancellable = true)
    public void teleportEntity(Entity entityIn, CallbackInfo ci) {
        if (Config.CONFIG.antiEnd.get()) {
            ci.cancel();
        }
    }
}
