package com.example.secguard.network

import android.util.Log

data class Packet(
    val srcIp: String,
    val dstIp: String,
    val srcPort: Int,
    val dstPort: Int,
    val protocol: String,
    val payload: ByteArray
)

object PacketParser {

    fun parseRawPacket(rawData: ByteArray): Packet {
        // TODO: implement real parsing
        Log.d("PacketParser", "Parsing raw packet of size: ${rawData.size}")
        return Packet(
            srcIp = "0.0.0.0",
            dstIp = "0.0.0.0",
            srcPort = 0,
            dstPort = 0,
            protocol = "TCP",
            payload = rawData
        )
    }
}
