package com.example.relics.screen;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.screen.slot.Slot;
import net.minecraft.text.Text;

public class RestorationTableScreen extends HandledScreen<RestorationTableScreenHandler> {
    public RestorationTableScreen(RestorationTableScreenHandler handler, PlayerInventory inventory, Text title) {
        super(handler, inventory, title);
    }

    @Override
    protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
        // Фон рисуется прямоугольниками: PNG-текстура не нужна
        context.fill(x, y, x + backgroundWidth, y + backgroundHeight, 0xFFC6C6C6);
        for (Slot slot : handler.slots) {
            int sx = x + slot.x;
            int sy = y + slot.y;
            context.fill(sx - 1, sy - 1, sx + 17, sy + 17, 0xFF373737);
            context.fill(sx, sy, sx + 16, sy + 16, 0xFF8B8B8B);
        }
        context.drawText(textRenderer, "+", x + 66, y + 39, 0xFF404040, false);
        context.drawText(textRenderer, "->", x + 107, y + 39, 0xFF404040, false);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        drawMouseoverTooltip(context, mouseX, mouseY);
    }
}
