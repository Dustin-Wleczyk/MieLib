package cn.xm1221.MieLib.mixin;

import at.petrak.hexcasting.client.gui.GuiSpellcasting;
import cn.xm1221.MieLib.registry.DrawPatternHook;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(value = GuiSpellcasting.class, remap = false)
public abstract class GuiSpellcastingMixin {
    @ModifyArgs(method = "extractRenderState", require = 2, allow = 2, at = @At(value = "INVOKE",
        target = "Lat/petrak/hexcasting/client/render/RenderLib;drawPatternFromPoints"
            + "(Lorg/joml/Matrix4f;Ljava/util/List;Ljava/util/Set;ZIIFFFDLat/petrak/hexcasting/client/render/PatternMesh;ZZ)V"))
    private void mielib$applyDrawWorkers(Args arguments) {
        if (DrawPatternHook.INSTANCE.isEmpty()) return;
        var result = DrawPatternHook.effect(arguments.get(3), arguments.get(4), arguments.get(5),
            arguments.get(6), arguments.get(9));
        arguments.set(3, result.getDrawLast());
        arguments.set(4, result.getTail());
        arguments.set(5, result.getHead());
        arguments.set(6, result.getFlowIrregular());
    }
}
