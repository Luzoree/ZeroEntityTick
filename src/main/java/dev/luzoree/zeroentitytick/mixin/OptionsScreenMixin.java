package dev.luzoree.zeroentitytick.mixin;

import dev.luzoree.zeroentitytick.client.ZeroEntityTickConfigScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(OptionsScreen.class)
public abstract class OptionsScreenMixin extends Screen {
    protected OptionsScreenMixin(Text title) {
        super(title);
    }

    @Inject(method = "init()V", at = @At("TAIL"))
    private void zeroentitytick$addSettingsButton(CallbackInfo ci) {
        this.addDrawableChild(ButtonWidget.builder(Text.literal("ZeroEntityTick"), button ->
                this.client.setScreen(new ZeroEntityTickConfigScreen((Screen) (Object) this)))
                .dimensions(8, this.height - 28, 132, 20).build());
    }
}
