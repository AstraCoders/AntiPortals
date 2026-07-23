package com.carmellium.antiportals.mixin;

import com.carmellium.antiportals.platform.Services;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.level.portal.PortalShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.Optional;

/*
 * @author Lucasmellof, Lucas de Mello Freitas created on 3/26/25
 */
@Mixin(BaseFireBlock.class)
public class MixinBaseFireBlock {
	@Redirect(method = "onPlace", at = @At(value = "INVOKE", target = "Ljava/util/Optional;isPresent()Z"))
	public boolean onPlaceRedirect(Optional<PortalShape> instance) {
		if (Services.PLATFORM.isNetherEnabled() && Services.PLATFORM.isNetherPortalCreationDisabled()) {
			return false;
		}
		return instance.isPresent();
	}
}
