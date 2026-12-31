package net.vulkanmod.mixin.ansh;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.vulkanmod.Initializer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public class AnshHudMixin {

    @Shadow @Final private Minecraft minecraft;

    @Inject(method = "render", at = @At("TAIL"))
    private void ansh$renderFpsHud(GuiGraphics guiGraphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        if (!Initializer.CONFIG.showFpsHud || this.minecraft.options.hideGui) {
            return;
        }

        int fps = this.minecraft.getFps();
        Runtime runtime = Runtime.getRuntime();
        long usedMb = (runtime.totalMemory() - runtime.freeMemory()) / (1024 * 1024);
        long maxMb = runtime.maxMemory() / (1024 * 1024);

        String text = "VulkanMod X Ansh | " + fps + " FPS | RAM: " + usedMb + "/" + maxMb + "MB";
        guiGraphics.drawString(this.minecraft.font, text, 6, 6, 0xFFFFFFFF, true);
    }
}
