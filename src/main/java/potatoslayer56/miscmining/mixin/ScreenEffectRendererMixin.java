package potatoslayer56.miscmining.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.ScreenEffectRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static potatoslayer56.miscmining.config.Variables.removeClippedOverlay;

@Mixin(ScreenEffectRenderer.class)
public class ScreenEffectRendererMixin {

  @Inject(method = "submitBlockSprite", at = @At("HEAD"), cancellable = true)
  private static void onRenderBlockOverlay(final Identifier atlasLocation, final float u0, final float v0, final float u1, final float v1, final PoseStack poseStack, final SubmitNodeCollector submitNodeCollector, final int color, CallbackInfo ci) {
    if (removeClippedOverlay) {
      ci.cancel();
    }
  }
}