package cn.xm1221.MieLib.networking.msg

import cn.xm1221.MieLib.config.MielibServerConfig
import net.minecraft.network.FriendlyByteBuf
import net.minecraft.network.RegistryFriendlyByteBuf
import net.minecraft.network.codec.StreamCodec
import net.minecraft.network.protocol.common.custom.CustomPacketPayload
import cn.xm1221.MieLib.Mielib

data class MsgSyncConfigS2C(val serverConfig: MielibServerConfig.ServerConfig) : MielibMessageS2C {
    override fun type() = TYPE

    companion object : MielibMessageCompanion<MsgSyncConfigS2C> {
        @JvmField
        val TYPE = CustomPacketPayload.Type<MsgSyncConfigS2C>(Mielib.id("sync_config"))
        @JvmField
        val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, MsgSyncConfigS2C> =
            StreamCodec.of({ buf, message -> message.serverConfig.encode(buf) }, { decode(it) })

        override val type = MsgSyncConfigS2C::class.java

        override fun decode(buf: FriendlyByteBuf) = MsgSyncConfigS2C(
            serverConfig = MielibServerConfig.ServerConfig().decode(buf),
        )

        override fun MsgSyncConfigS2C.encode(buf: FriendlyByteBuf) {
            serverConfig.encode(buf)
        }
    }
}
