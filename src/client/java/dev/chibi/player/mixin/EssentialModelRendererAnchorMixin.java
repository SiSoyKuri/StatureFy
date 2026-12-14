package dev.chibi.player.mixin;

import dev.chibi.player.AvatarPreviewDuck;
import dev.chibi.player.BodyProfile;
import dev.chibi.player.StaturefyConfig;
import dev.chibi.player.StaturefyRenderContext;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import java.util.Set;

@Pseudo
@Mixin(targets = "gg.essential.cosmetics.EssentialModelRenderer", remap = false)
public abstract class EssentialModelRendererAnchorMixin {
    private static final String RENDER = "render(Lgg/essential/universal/UMatrixStack;Lgg/essential/model/backend/RenderBackend$CommandQueue;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;Lgg/essential/cosmetics/CosmeticsRenderState;ILjava/util/Set;ZZ)V";

    @Inject(method = RENDER, at = @At("HEAD"), require = 0)
    private void staturefy$begin(@Coerce Object matrices, @Coerce Object queue, AvatarRenderState avatar,
            @Coerce Object cosmetics, int light, Set<?> parts, boolean first, boolean second, CallbackInfo ci) {
        BodyProfile forced = ((AvatarPreviewDuck) avatar).staturefy$previewProfile();
        StaturefyRenderContext.push(forced != null ? forced : StaturefyConfig.profileFor(avatar));
    }

    @Inject(method = RENDER, at = @At("RETURN"), require = 0)
    private void staturefy$end(CallbackInfo ci) {
        StaturefyRenderContext.pop();
    }

    @Redirect(method = RENDER, at = @At(value = "FIELD", target = "Lnet/minecraft/client/model/geom/ModelPart;xScale:F"), require = 0)
    private float staturefy$anchorX(ModelPart part) {
        float factor = StaturefyRenderContext.current().headScale();
        return factor == 1.0F ? part.xScale : factor;
    }

    @Redirect(method = RENDER, at = @At(value = "FIELD", target = "Lnet/minecraft/client/model/geom/ModelPart;yScale:F"), require = 0)
    private float staturefy$anchorY(ModelPart part) {
        float factor = StaturefyRenderContext.current().headScale();
        return factor == 1.0F ? part.yScale : factor;
    }

    @Redirect(method = RENDER, at = @At(value = "FIELD", target = "Lnet/minecraft/client/model/geom/ModelPart;zScale:F"), require = 0)
    private float staturefy$anchorZ(ModelPart part) {
        float factor = StaturefyRenderContext.current().headScale();
        return factor == 1.0F ? part.zScale : factor;
    }
}
