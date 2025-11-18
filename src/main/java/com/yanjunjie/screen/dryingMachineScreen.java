package com.yanjunjie.screen;

import com.mojang.blaze3d.systems.RenderSystem;
import com.yanjunjie.YjjMod;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class dryingMachineScreen  extends HandledScreen<dryingMachineScreenHander> {
    private static final Identifier TEXTURE=new Identifier(YjjMod.MOD_ID,"textures/gui/drying_machine.png");

    public dryingMachineScreen(dryingMachineScreenHander handler, PlayerInventory inventory, Text title) {
        super(handler, inventory, title);
    }
    @Override
    protected void init() {
        super.init();
        titleY = 1000;
        playerInventoryTitleY = 1000;
    }
    private void renderFuelProgress(DrawContext context, int x, int y) {
        int fuelProgress = handler.getScaledFuelProgress();
        if (fuelProgress > 0) {
            // 绘制燃料燃烧进度条（示例：从下往上填充，纹理 UV 为 (176, 37)）
            context.drawTexture(
                    TEXTURE,
                    x + 57,                // 燃料槽在 GUI 的 X 位置
                    y + 37 + 11 - fuelProgress, // 燃料槽在 GUI 的 Y 位置（从下往上增长）
                    175, 0,               // 纹理中“燃料进度条”的 UV 坐标（需与纹理文件匹配）
                    14, fuelProgress       // 进度条的宽度、高度（随燃料剩余时间变化）
            );
        }
    }

    @Override
    protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
        RenderSystem.setShader(GameRenderer::getPositionTexProgram);
        RenderSystem.setShaderColor(1f, 1f, 1f, 1f);
        RenderSystem.setShaderTexture(0, TEXTURE);
        int x = (width - backgroundWidth) / 2;
        int y = (height - backgroundHeight) / 2;
        context.drawTexture(TEXTURE, x, y, 0, 0, backgroundWidth, backgroundHeight);

        renderFuelProgress(context, x, y);
        renderProgressArrow(context, x, y);
    }

    private void renderProgressArrow(DrawContext context, int x, int y) {
        if (handler.isCrafting()){
            context.drawTexture(TEXTURE, x + 80, y + 34, 176, 13, handler.getScaledProgress(),16);
        }
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context);
        super.render(context, mouseX, mouseY, delta);
        drawMouseoverTooltip(context, mouseX, mouseY);
    }

}
