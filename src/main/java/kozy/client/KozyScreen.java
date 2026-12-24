package kozy.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class KozyScreen extends Screen {

    public KozyScreen() {
        super(Text.literal("Kozy Client"));
    }

    @Override
    protected void init() {
        int y = 46;

        for (Module m : Modules.ALL) {
            ButtonWidget b = ButtonWidget.builder(label(m), btn -> {
                m.on = !m.on;
                btn.setMessage(label(m));
            }).dimensions(this.width / 2 - 100, y, 200, 20).build();

            addDrawableChild(b);
            y += 24;
        }
    }

    private static Text label(Module m) {
        return Text.literal(m.name + "  " + (m.on ? "\u00a7aON" : "\u00a78OFF"));
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        renderBackground(ctx, mouseX, mouseY, delta);
        ctx.drawCenteredTextWithShadow(this.textRenderer, "\u00a7bKozy \u00a7fClient", this.width / 2, 16, 0xFFFFFFFF);
        ctx.drawCenteredTextWithShadow(this.textRenderer, "\u00a78v1.5 \u00a77| \u00a78RSHIFT", this.width / 2, 30, 0xFFFFFFFF);
        super.render(ctx, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
