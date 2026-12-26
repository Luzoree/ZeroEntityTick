package dev.luzoree.zeroentitytick.mixin;

import dev.luzoree.zeroentitytick.ZeroEntityTick;
import net.minecraft.entity.mob.MobEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MobEntity.class)
public abstract class MobEntityMixin {
    @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
    private void zeroentitytick$stopMobTick(CallbackInfo ci) {
        if (ZeroEntityTick.DISABLE_MOB_TICKS) {
            ci.cancel();
        }
    }
}