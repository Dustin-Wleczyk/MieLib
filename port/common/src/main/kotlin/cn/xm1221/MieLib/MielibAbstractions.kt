@file:JvmName("MielibAbstractions")

package cn.xm1221.MieLib

import cn.xm1221.MieLib.registry.MielibRegistrar

fun initRegistries(vararg registries: MielibRegistrar<*>) {
    for (registry in registries) {
        initRegistry(registry)
    }
}

fun <T : Any> initRegistry(registrar: MielibRegistrar<T>) {
    platform.register(registrar)
}

interface RegistryPlatform {
    fun <T : Any> register(registrar: MielibRegistrar<T>)
}

private lateinit var platform: RegistryPlatform

fun bindRegistryPlatform(registryPlatform: RegistryPlatform) {
    check(!::platform.isInitialized) { "MieLib registry platform already bound" }
    platform = registryPlatform
}
