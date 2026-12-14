package dev.chibi.player.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.gen.Invoker;

@Pseudo
@Mixin(targets = "gg.essential.model.util.UMatrixStack", remap = false)
public interface EssentialMatrixAccess {
    @Invoker("scale")
    void staturefy$scale(float x, float y, float z);
}
