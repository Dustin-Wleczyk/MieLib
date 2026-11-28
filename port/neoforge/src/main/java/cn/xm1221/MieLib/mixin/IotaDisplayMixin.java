package cn.xm1221.MieLib.mixin;

import at.petrak.hexcasting.api.casting.iota.Iota;
import at.petrak.hexcasting.api.client.IotaClientDisplay;
import cn.xm1221.MieLib.registry.IotaDisplayHook;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = IotaClientDisplay.class, remap = false)
public abstract class IotaDisplayMixin {
    @Redirect(method = "displayWithMaxWidth", require = 1, at = @At(value = "INVOKE",
        target = "Lat/petrak/hexcasting/api/casting/iota/Iota;display()Lnet/minecraft/network/chat/Component;"))
    private static Component mielib$displayBeforeLayout(Iota iota) {
        return IotaDisplayHook.displayOf(iota, iota.display());
    }
}
