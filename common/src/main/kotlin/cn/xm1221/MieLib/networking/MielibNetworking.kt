package cn.xm1221.MieLib.networking

import cn.xm1221.MieLib.networking.msg.MsgSyncConfigS2C
import dev.architectury.networking.NetworkManager

object MielibNetworking {
    fun init() {
        NetworkManager.registerS2C(MsgSyncConfigS2C.TYPE, MsgSyncConfigS2C.STREAM_CODEC) { message, context ->
            MsgSyncConfigS2C.apply(message) { context }
        }
    }
}
