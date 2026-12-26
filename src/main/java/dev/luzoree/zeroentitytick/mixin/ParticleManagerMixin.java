package dev.luzoree.zeroentitytick.mixin;

import dev.luzoree.zeroentitytick.ZeroEntityTick;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.particle.ParticleEffect;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ParticleManager.class)
public abstract class ParticleManagerMixin {
    @Inject(method = "addParticle", at = @At("HEAD"), cancellable = true)
    private void zeroentitytick$disableParticles(ParticleEffect parameters,
            double x, double y, double z, double velocityX, double velocityY, double velocityZ,
            CallbackInfo ci) {
        if (ZeroEntityTick.DISABLE_PARTICLES) {
            ci.cancel();
        }
    }
}