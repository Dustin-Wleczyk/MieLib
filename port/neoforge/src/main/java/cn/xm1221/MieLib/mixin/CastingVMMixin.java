package cn.xm1221.MieLib.mixin;

import at.petrak.hexcasting.api.casting.eval.CastingEnvironment;
import at.petrak.hexcasting.api.casting.eval.vm.CastingVM;
import cn.xm1221.MieLib.vm.CastingVMEnvAccess;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(CastingVM.class)
public abstract class CastingVMMixin implements CastingVMEnvAccess {
    @Override
    public void mielib$replaceEnv(CastingEnvironment next) {
        ((CastingVM) (Object) this).replaceEnvironment(next);
    }
}
