package net.serveratelier.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.components.SpriteIconButton;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.serveratelier.screen.InfoScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.CLIENT)
@Mixin(TitleScreen.class)
public abstract class TitleScreenMixin extends Screen {

    public TitleScreenMixin(Component component) {
        super(component);
    }

    @Inject(method = "init", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/TitleScreen;realmsNotificationsEnabled()Z"))
    private void initMixin(CallbackInfo info) {
        SpriteIconButton spriteIconButton = this.addRenderableWidget(
                SpriteIconButton.builder(Component.translatable("options.language"), button -> this.minecraft.setScreen(new InfoScreen()), true)
                        .width(20).sprite(ResourceLocation.fromNamespaceAndPath("serveratelier", "sa_logo"), 15, 15).build());
        spriteIconButton.setPosition(this.width / 2 + 100 + 4, this.height / 4 + 48 + 48);
    }
}
