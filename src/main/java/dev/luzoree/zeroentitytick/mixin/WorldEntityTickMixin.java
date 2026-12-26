package dev.luzoree.zeroentitytick.mixin;

import dev.luzoree.zeroentitytick.ZeroEntityTick;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.Consumer;

@Mixin(World.class)
public abstract class WorldEntityTickMixin {
    @Inject(method = "tickEntity", at = @At("HEAD"), cancellable = true)
    private <T extends Entity> void zeroentitytick$skipNonPlayerTicks(Consumer<T> tickConsumer, T entity, CallbackInfo ci) {
        if (ZeroEntityTick.DISABLE_NON_PLAYER_ENTITY_TICKS && !(entity instanceof PlayerEntity)) {
            ci.cancel();
        }
    }
}
