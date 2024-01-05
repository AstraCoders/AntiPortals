package com.lucasmellof.antiportals;

import net.minecraftforge.fml.loading.FMLLoader;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.List;
import java.util.Set;

/*
 * @author Lucasmellof, Lucas de Mello Freitas created on 05/01/2024
 */
public class AntiPortalsMixinPlugin implements IMixinConfigPlugin {
	@Override
	public void onLoad(String s) {

	}

	@Override
	public String getRefMapperConfig() {
		return null;
	}

	@Override
	public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
		if (!mixinClassName.contains("com.lucasmellof.antiportals.mixins.mods")) {
			return true;
		}
		AntiPortals.LOGGER.info("Loading mixin " + mixinClassName);
		// com.lucasmellof.antiportals.mixins.mods.<MOD_ID>.<CLASS>
		String modId = mixinClassName.split("\\.")[5];
		boolean loaded = FMLLoader.getLoadingModList().getModFileById(modId) != null;
		if (!loaded) {
			AntiPortals.LOGGER.info("Mixin " + mixinClassName + " not loaded, skipping... mod id: " + modId );
			return false;
		}
		return true;
	}

	@Override
	public void acceptTargets(Set<String> set, Set<String> set1) {

	}

	@Override
	public List<String> getMixins() {
		return null;
	}

	@Override
	public void preApply(String s, ClassNode classNode, String s1, IMixinInfo iMixinInfo) {

	}

	@Override
	public void postApply(String s, ClassNode classNode, String s1, IMixinInfo iMixinInfo) {

	}
}
