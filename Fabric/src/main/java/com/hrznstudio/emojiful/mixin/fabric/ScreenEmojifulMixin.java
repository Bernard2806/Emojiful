package com.hrznstudio.emojiful.mixin.fabric;

import com.hrznstudio.emojiful.EmojifulFabric;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public abstract class ScreenEmojifulMixin {

    @Inject(method = "setScreen(Lnet/minecraft/client/gui/screens/Screen;)V", at = @At("HEAD"), cancellable = true)
    private void emojiful_setScreenInject(Screen screen, CallbackInfo callbackInfo) {
        if (EmojifulFabric.ClientHandler.handleScreenInject((Gui) (Object) this, screen)) {
            callbackInfo.cancel();
        }
    }
}
