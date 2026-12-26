package dev.luzoree.zeroentitytick.mixin;

import dev.luzoree.zeroentitytick.ZeroEntityTick;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.WorldRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldRenderer.class)
public abstract class WorldRendererMixin {
    @Inject(method = "renderWeather", at = @At("HEAD"), cancellable = true)
    private void zeroentitytick$disableWeather(LightmapTextureManager manager, float tickDelta,
            double cameraX, double cameraY, double cameraZ, CallbackInfo ci) {
        if (ZeroEntityTick.DISABLE_WEATHER_VISUALS) {
            ci.cancel();
        }
    }
}