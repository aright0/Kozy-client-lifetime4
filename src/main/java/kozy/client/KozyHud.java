package kozy.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;

public final class KozyHud {

    private KozyHud() {}

    public static void draw(DrawContext ctx) {
        try {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.player == null || mc.options.hudHidden) return;

            TextRenderer tr = mc.textRenderer;
            int y = 5;

            ctx.drawTextWithShadow(tr, "\u00a7bKozy \u00a7fClient", 5, y, 0xFFFFFFFF);
            y += 11;
            ctx.drawTextWithShadow(tr, "\u00a78v1.5", 5, y, 0xFFAAAAAA);
            y += 13;

            for (Module m : Modules.ALL) {
                if (!m.on) continue;
                ctx.drawTextWithShadow(tr, "\u00a7f" + m.name, 5, y, 0xFFFFFFFF);
                y += 10;
            }
        } catch (Throwable ignored) {}
    }
}
