package com.example.secguard.network

import android.util.Log
import com.example.secguard.data.XdrEvent
import com.example.secguard.security.XdrEventModels
import com.example.secguard.security.VmdrEngine
import com.example.secguard.core.AutoActionManager

enum class FlowType {
    NORMAL, SUSPICIOUS, MALICIOUS
}

object FlowClassifier {

    fun classifyPacket(packet: Packet): FlowType {
        val flowType = when {
            packet.dstPort < 1024 -> FlowType.SUSPICIOUS
            else -> FlowType.NORMAL
        }
        Log.d("FlowClassifier", "Packet classified as: $flowType")

        // Automatically generate XDR event if suspicious or malicious
        if (flowType != FlowType.NORMAL) {
            val severity = when (flowType) {
                FlowType.SUSPICIOUS -> "Medium"   // Orange
                FlowType.MALICIOUS -> "Critical"  // Red
                else -> "Low"
            }
            val event = XdrEvent(
                type = "NetworkFlow",
                source = "${packet.srcIp}:${packet.srcPort} -> ${packet.dstIp}:${packet.dstPort}",
                details = "Detected ${flowType.name} flow",
                severity = severity
            )
            XdrEventModels.logEvent(event)
            VmdrEngine.runEndToEndScan()  // trigger VMDR scan for this event
            AutoActionManager.executeAction(event)
        }

        return flowType
    }
}
