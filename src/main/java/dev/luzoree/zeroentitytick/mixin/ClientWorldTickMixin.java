package dev.luzoree.zeroentitytick.mixin;

import dev.luzoree.zeroentitytick.ZeroEntityTick;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientWorld.class)
public abstract class ClientWorldTickMixin {
    @Inject(method = "tickEntity", at = @At("HEAD"), cancellable = true)
    private void zeroentitytick$skipClientNonPlayerTicks(Entity entity, CallbackInfo ci) {
        if (ZeroEntityTick.DISABLE_NON_PLAYER_ENTITY_TICKS && !(entity instanceof PlayerEntity)) {
            ci.cancel();
        }
    }
}
