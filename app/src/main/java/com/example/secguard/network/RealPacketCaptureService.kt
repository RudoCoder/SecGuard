package com.example.secguard.network

import android.app.Notification
import android.content.Intent
import android.net.VpnService
import android.os.IBinder
import android.util.Log
import com.example.secguard.data.XdrEvent
import com.example.secguard.security.XdrEventModels
import com.example.secguard.security.VmdrEngine
import com.example.secguard.core.AutoActionManager
import kotlinx.coroutines.*

class RealPacketCaptureService : VpnService() {

    private val scope = CoroutineScope(Dispatchers.IO + Job())
    private var isRunning = false

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.d("PacketCaptureService", "Service started")
        startForeground(1, buildForegroundNotification())
        startPacketCapture()
        return Service.START_STICKY
    }

    private fun buildForegroundNotification(): Notification {
        return Notification.Builder(this, "secguard_channel")
            .setContentTitle("SecGuard Packet Capture")
            .setContentText("Monitoring network traffic...")
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .build()
    }

    private fun startPacketCapture() {
        isRunning = true
        scope.launch {
            while (isRunning) {
                val rawData = ByteArray(0) // dummy packet
                val packet = PacketParser.parseRawPacket(rawData)
                val flowType = FlowClassifier.classifyPacket(packet)
                if (flowType != FlowType.NORMAL) {
                    Log.d("PacketCaptureService", "Suspicious packet detected: $packet")
                    // XDR and remediation triggered automatically inside FlowClassifier
                }
                delay(1000)
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        isRunning = false
        scope.cancel()
        Log.d("PacketCaptureService", "Service stopped")
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
