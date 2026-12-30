package cn.xm1221.MieLib.networking.msg

import dev.architectury.networking.NetworkManager
import dev.architectury.utils.Env
import dev.architectury.networking.NetworkManager.PacketContext
import cn.xm1221.MieLib.Mielib
import cn.xm1221.MieLib.networking.handler.applyOnClient
import cn.xm1221.MieLib.networking.handler.applyOnServer
import net.minecraft.network.protocol.common.custom.CustomPacketPayload
import net.minecraft.network.FriendlyByteBuf
import net.minecraft.server.level.ServerPlayer
import java.util.function.Supplier

sealed interface MielibMessage : CustomPacketPayload

sealed interface MielibMessageC2S : MielibMessage {
    fun sendToServer() {
        NetworkManager.sendToServer(this)
    }
}

sealed interface MielibMessageS2C : MielibMessage {
    fun sendToPlayer(player: ServerPlayer) {
        NetworkManager.sendToPlayer(player, this)
    }

    fun sendToPlayers(players: Iterable<ServerPlayer>) {
        NetworkManager.sendToPlayers(players, this)
    }
}

sealed interface MielibMessageCompanion<T : MielibMessage> {
    val type: Class<T>

    fun decode(buf: FriendlyByteBuf): T

    fun T.encode(buf: FriendlyByteBuf)

    fun apply(msg: T, supplier: Supplier<PacketContext>) {
        val ctx = supplier.get()
        when (ctx.environment) {
            Env.SERVER, null -> {
                Mielib.LOGGER.debug("Server received packet from {}: {}", ctx.player.name.string, this)
                when (msg) {
                    is MielibMessageC2S -> msg.applyOnServer(ctx)
                    else -> Mielib.LOGGER.warn("Message not handled on server: {}", msg::class)
                }
            }
            Env.CLIENT -> {
                Mielib.LOGGER.debug("Client received packet: {}", this)
                when (msg) {
                    is MielibMessageS2C -> msg.applyOnClient(ctx)
                    else -> Mielib.LOGGER.warn("Message not handled on client: {}", msg::class)
                }
            }
        }
    }

}
