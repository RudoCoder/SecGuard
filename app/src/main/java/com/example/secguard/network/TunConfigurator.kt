package com.example.secguard.network

import android.net.VpnService
import android.util.Log
import java.net.InetSocketAddress

object TunConfigurator {

    fun configureTun(vpnService: VpnService, address: String = "10.0.0.2", prefix: Int = 24): VpnService.Builder {
        val builder = vpnService.Builder()
            .addAddress(address, prefix)
            .addRoute("0.0.0.0", 0)
        Log.d("TunConfigurator", "Configured TUN interface at $address/$prefix")
        return builder
    }
}
