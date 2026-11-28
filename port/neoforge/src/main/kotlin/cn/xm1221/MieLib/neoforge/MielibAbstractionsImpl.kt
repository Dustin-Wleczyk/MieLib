@file:JvmName("MielibAbstractionsImpl")

package cn.xm1221.MieLib.neoforge

import cn.xm1221.MieLib.RegistryPlatform
import cn.xm1221.MieLib.registry.MielibRegistrar
import net.neoforged.bus.api.IEventBus
import net.neoforged.neoforge.registries.RegisterEvent

internal class NeoForgeRegistryPlatform(private val bus: IEventBus) : RegistryPlatform {
    override fun <T : Any> register(registrar: MielibRegistrar<T>) {
        bus.addListener { event: RegisterEvent ->
            event.register(registrar.registryKey) { helper ->
                registrar.init { id, value -> helper.register(id, value) }
            }
        }
    }
}
