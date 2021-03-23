package com.brpacks.antiportals;

import org.spongepowered.asm.mixin.Mixins;
import org.spongepowered.asm.mixin.connect.IMixinConnector;

/*
 * @author Lucasmellof, Lucas de Mello Freitas created on 23/03/2021
 */
public class MixinConnector implements IMixinConnector {
    @Override
    public void connect() {
        Mixins.addConfiguration("antiportals.mixins.json");
    }
}
