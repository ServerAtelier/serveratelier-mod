package net.serveratelier.screen;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.Util;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.SplashRenderer;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import org.jetbrains.annotations.Nullable;

@Environment(EnvType.CLIENT)
public class InfoScreen extends Screen {

    private static final ResourceLocation LOGO = ResourceLocation.fromNamespaceAndPath("serveratelier", "textures/gui/sprites/sa_logo.png");

    @Nullable
    private SplashRenderer splash;

    private final Component TITLE = Component.translatable("gui.serveratelier.serveratelier");
    private final Component GET_MODPACK_SERVER = Component.translatable("gui.serveratelier.get_modpack_server");
    private final Component WHAT_WE_OFFER = Component.translatable("gui.serveratelier.what_we_offer");
    private final Component SLOGAN = Component.translatable("gui.serveratelier.slogan");
    private final Component SPLASH = Component.translatable("gui.serveratelier.splash");

    private static final RandomSource RANDOM = RandomSource.create();

    public InfoScreen() {
        super(CommonComponents.EMPTY);
    }

    @Override
    protected void init() {
        super.init();

        if (this.splash == null) {
            String[] splashes = SPLASH.getString().split("#");
            this.splash = new SplashRenderer(splashes[RANDOM.nextInt(splashes.length)]);
        }

        int i = this.height / 2 + 60;

        this.addRenderableWidget(Button.builder(Component.translatable("gui.serveratelier.get_server"), button -> {
            Util.getPlatform().openUri("https://www.serveratelier.com/selector/minecraft");
            this.onClose();
        }).bounds(this.width / 2 - 155, i, 150, 20).build());
        this.addRenderableWidget(Button.builder(CommonComponents.GUI_BACK, button -> this.onClose()).bounds(this.width / 2 - 155 + 160, i, 150, 20).build());
    }

    @Override
    public void render(GuiGraphics guiGraphics, int i, int j, float f) {
        super.render(guiGraphics, i, j, f);

        int x = this.width / 2;
        int y = this.height / 2;
        guiGraphics.pose().pushPose();

        guiGraphics.pose().translate(x, y / 3, 0f);
        guiGraphics.blit(LOGO, font.width(TITLE) / 2 - 140, -10, 32, 32, 0, 0, 256, 256, 256, 256);
        guiGraphics.pose().scale(2f, 2f, 2f);
        guiGraphics.drawCenteredString(this.font, TITLE, 0, 0, 16777215);
        guiGraphics.pose().popPose();

        guiGraphics.drawCenteredString(this.font, GET_MODPACK_SERVER, x, y - 50, 16777215);
        guiGraphics.drawCenteredString(this.font, WHAT_WE_OFFER, x, y - 30, 16777215);
        for (int u = 1; u <= 3; u++) {
            guiGraphics.drawCenteredString(this.font, Component.translatable("gui.serveratelier.keyword_" + u), x, y - 24 + u * 12, 16777215);
        }
        guiGraphics.drawCenteredString(this.font, SLOGAN, x, y + 40, 16777215);

        if (this.splash != null && !this.minecraft.options.hideSplashTexts().get()) {
            this.splash.render(guiGraphics, this.width, this.font, y);
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
