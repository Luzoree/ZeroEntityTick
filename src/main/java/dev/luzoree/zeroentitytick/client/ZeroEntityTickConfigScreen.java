package dev.luzoree.zeroentitytick.client;

import dev.luzoree.zeroentitytick.ZeroEntityTick;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

public final class ZeroEntityTickConfigScreen extends Screen {
    private final Screen parent;

    public ZeroEntityTickConfigScreen(Screen parent) {
        super(Text.literal("ZeroEntityTick - FPS Settings"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int buttonWidth = Math.min(340, this.width - 24);
        int x = (this.width - buttonWidth) / 2;
        int startY = 68;
        int rowGap = 49;

        addToggle("Matikan Particle", () -> ZeroEntityTick.DISABLE_PARTICLES,
                value -> ZeroEntityTick.DISABLE_PARTICLES = value, x, startY, buttonWidth);
        addToggle("Matikan Visual Cuaca", () -> ZeroEntityTick.DISABLE_WEATHER_VISUALS,
                value -> ZeroEntityTick.DISABLE_WEATHER_VISUALS = value, x, startY + rowGap, buttonWidth);
        addToggle("Matikan Mob AI & Tick", () -> ZeroEntityTick.DISABLE_MOB_TICKS,
                value -> ZeroEntityTick.DISABLE_MOB_TICKS = value, x, startY + rowGap * 2, buttonWidth);
        addToggle("Hentikan Tick Semua Entity Non-Player", () -> ZeroEntityTick.DISABLE_NON_PLAYER_ENTITY_TICKS,
                value -> ZeroEntityTick.DISABLE_NON_PLAYER_ENTITY_TICKS = value, x, startY + rowGap * 3, buttonWidth);
        addToggle("Sembunyikan Entity Non-Player", () -> ZeroEntityTick.HIDE_NON_PLAYER_ENTITIES,
                value -> ZeroEntityTick.HIDE_NON_PLAYER_ENTITIES = value, x, startY + rowGap * 4, buttonWidth);

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Selesai"), button -> this.client.setScreen(this.parent))
                .dimensions(x, this.height - 30, buttonWidth, 20).build());
    }

    private void addToggle(String name, BooleanSupplier current, Consumer<Boolean> setter,
                           int x, int y, int width) {
        this.addDrawableChild(ButtonWidget.builder(toggleText(name, current.getAsBoolean()), button -> {
            boolean next = !current.getAsBoolean();
            setter.accept(next);
            button.setMessage(toggleText(name, next));
            ZeroEntityTick.saveConfig();
        }).dimensions(x, y, width, 22).build());
    }

    private static Text toggleText(String name, boolean enabled) {
        return Text.literal(name + " : " + (enabled ? "ON" : "OFF"));
    }

    @Override
    public void render(net.minecraft.client.gui.DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context);
        context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, 22, 0xFFFFFF);
        context.drawCenteredTextWithShadow(this.textRenderer,
                Text.literal("Perubahan disimpan otomatis. ON = fitur optimasi aktif."),
                this.width / 2, 43, 0xBEBEBE);

        int center = this.width / 2;
        int startY = 68;
        int rowGap = 49;
        drawDescription(context, "Mencegah partikel Minecraft baru dibuat.", center, startY + 26);
        drawDescription(context, "Menghilangkan hujan dan salju yang dirender.", center, startY + rowGap + 26);
        drawDescription(context, "Menghentikan tick mob sehingga AI mob tidak berjalan.", center, startY + rowGap * 2 + 26);
        drawDescription(context, "Membekukan item, proyektil, kendaraan, mob, dan entity lain; player tetap berjalan.", center, startY + rowGap * 3 + 26);
        drawDescription(context, "Menyembunyikan render entity selain player, termasuk item dan XP orb.", center, startY + rowGap * 4 + 26);
        super.render(context, mouseX, mouseY, delta);
    }

    private void drawDescription(net.minecraft.client.gui.DrawContext context, String message, int x, int y) {
        context.drawCenteredTextWithShadow(this.textRenderer, Text.literal(message), x, y, 0xBEBEBE);
    }

    @Override
    public void close() {
        this.client.setScreen(this.parent);
    }
}
