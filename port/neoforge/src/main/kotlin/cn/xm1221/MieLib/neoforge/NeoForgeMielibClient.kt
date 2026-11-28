package cn.xm1221.MieLib.neoforge

import cn.xm1221.MieLib.Mielib
import cn.xm1221.MieLib.MielibClient
import net.neoforged.api.distmarker.Dist
import net.neoforged.bus.api.IEventBus
import net.neoforged.fml.ModContainer
import net.neoforged.fml.common.Mod
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent
import net.neoforged.neoforge.client.gui.IConfigScreenFactory

@Mod(value = Mielib.MODID, dist = [Dist.CLIENT])
class NeoForgeMielibClient(bus: IEventBus, container: ModContainer) {
    init {
        bus.addListener { _: FMLClientSetupEvent -> MielibClient.init() }
        container.registerExtensionPoint(IConfigScreenFactory::class.java, IConfigScreenFactory { _, parent ->
            MielibClient.getConfigScreen(parent)
        })
    }
}
