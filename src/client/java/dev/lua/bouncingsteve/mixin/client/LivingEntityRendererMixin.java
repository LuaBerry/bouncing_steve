package dev.lua.bouncingsteve.mixin.client;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.lua.bouncingsteve.BounceAnimation;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererMixin {
    /**
     * Apply the transform after the renderer creates its private pose frame.
     * The pose is popped by vanilla later, so names, shadows and later entities
     * do not inherit this scale.
     */
    @Inject(
            method = "render(" +
                    "Lnet/minecraft/world/entity/LivingEntity;" +
                    "FF" +
                    "Lcom/mojang/blaze3d/vertex/PoseStack;" +
                    "Lnet/minecraft/client/renderer/MultiBufferSource;" +
                    "I)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/mojang/blaze3d/vertex/PoseStack;pushPose()V",
                    ordinal = 0,
                    shift = At.Shift.AFTER
            )
    )
    private void bouncingSteve$applySquashAndStretch(
            LivingEntity entity,
            float entityYaw,
            float tickDelta,
            PoseStack poseStack,
            MultiBufferSource bufferSource,
            int packedLight,
            CallbackInfo callbackInfo
    ) {
        BounceAnimation.Transform transform = BounceAnimation.current();

        // Translate first so the hop height itself is not compressed by Y scale.
        poseStack.translate(0.0, transform.lift(), 0.0);
        poseStack.scale(
                transform.horizontalScale(),
                transform.verticalScale(),
                transform.horizontalScale()
        );
    }
}
