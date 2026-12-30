package cn.xm1221.MieLib

import net.minecraft.resources.Identifier
import org.apache.logging.log4j.LogManager
import org.apache.logging.log4j.Logger
import cn.xm1221.MieLib.config.MielibServerConfig
import cn.xm1221.MieLib.registry.CastingVMHook
import at.petrak.hexcasting.api.casting.eval.vm.CastingVM
import cn.xm1221.MieLib.networking.MielibNetworking


object Mielib {
    const val MODID = "mielib"

    @JvmField
    val LOGGER: Logger = LogManager.getLogger(MODID)

    @JvmStatic
    fun id(path: String) = Identifier.fromNamespaceAndPath(MODID, path)

    fun init() {
        MielibServerConfig.init()
        MieIotas.init()
        CastingVM.installInstructionInterceptor(CastingVMHook::intercept)
        MielibNetworking.init()
        // HexCLI is not compiled on the 1.21 line yet. See HEXCLI.md.
    }

    fun initServer() {
        MielibServerConfig.initServer()
    }
}
