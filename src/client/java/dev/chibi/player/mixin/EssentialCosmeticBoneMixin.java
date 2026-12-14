package dev.chibi.player.mixin;

import dev.chibi.player.BodyProfile;
import dev.chibi.player.BodyProfiles;
import dev.chibi.player.StaturefyRenderContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(targets = "gg.essential.model.Bone", remap = false)
public abstract class EssentialCosmeticBoneMixin {
    @Unique private Boolean staturefy$head;

    @Inject(method = "applyTransform(Lgg/essential/model/util/UMatrixStack;)V",
        at = @At(value = "INVOKE", target = "Lgg/essential/model/util/UMatrixStack;translate(FFF)V", ordinal = 2),
        require = 0)
    private void staturefy$scaleHead(@Coerce Object matrices, CallbackInfo ci) {
        BodyProfile profile = StaturefyRenderContext.current();
        float boost = profile == BodyProfiles.CHIBI ? 1.45F : profile == BodyProfiles.TEEN ? 1.30F : 1.0F;
        if (boost == 1.0F) return;
        if (staturefy$head == null) {
            try {
                var field = getClass().getDeclaredField("part");
                field.setAccessible(true);
                staturefy$head = field.get(this) instanceof Enum<?> part && part.name().equals("HEAD");
            } catch (ReflectiveOperationException ignored) {
                staturefy$head = false;
            }
        }
        if (staturefy$head && matrices instanceof EssentialMatrixAccess stack) {
            stack.staturefy$scale(boost, boost, boost);
        }
    }
}
