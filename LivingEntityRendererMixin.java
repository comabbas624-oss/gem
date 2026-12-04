package com.example.fivegems.mixin;

import com.example.fivegems.GemType;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererMixin<T extends LivingEntity, S extends LivingEntityRenderState> {

    @Unique
    private static final ThreadLocal<Integer> FIVEGEMS_TINT = ThreadLocal.withInitial(() -> -1);

    @Inject(
            method = "updateRenderState(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;F)V",
            at = @At("TAIL")
    )
    private void fivegems$captureTint(T entity, S state, float tickDelta, CallbackInfo ci) {
        GemType gem = GemType.getActiveGem(entity);
        if (gem != null && gem != GemType.BLUE) {
            FIVEGEMS_TINT.set(gem.getRgbColor());
        } else {
            FIVEGEMS_TINT.remove();
        }
    }

    @ModifyArgs(
            method = "render(Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/render/entity/model/EntityModel;render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumer;IIII)V"
            )
    )
    private void fivegems$tintModel(Args args) {
        int rgb = FIVEGEMS_TINT.get();
        if (rgb != -1) {
            int r = (rgb >> 16) & 0xFF;
            int g = (rgb >> 8) & 0xFF;
            int b = rgb & 0xFF;
            int existingAlpha = (args.get(5) instanceof Integer a) ? a : -1;
            int argb = (existingAlpha & 0xFF000000) | (r << 16) | (g << 8) | b;
            args.set(5, argb);
        }
    }
}
