package cn.xm1221.MieLib.neoforge

import cn.xm1221.MieLib.Mielib
import cn.xm1221.MieLib.bindRegistryPlatform
import net.neoforged.bus.api.IEventBus
import net.neoforged.fml.common.Mod

@Mod(Mielib.MODID)
class NeoForgeMielib(bus: IEventBus) {
    init {
        bindRegistryPlatform(NeoForgeRegistryPlatform(bus))
        bus.addListener(NeoForgeMielibServer::init)
        Mielib.init()
    }
}
