package com.example.secguard.security

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Build
import android.util.Log

object AttackSurfaceManager {

    fun analyzeNetworkAttackSurface(context: Context): List<String> {
        val vulnerabilities = mutableListOf<String>()
        val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val network = connectivityManager.activeNetwork
        val capabilities = connectivityManager.getNetworkCapabilities(network)

        if (capabilities != null) {
            if (!capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)) {
                vulnerabilities.add("Device not on secure Wi-Fi")
            }
            if (!capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_NOT_METERED)) {
                vulnerabilities.add("Untrusted open network detected")
            }
        } else {
            vulnerabilities.add("No active network found")
        }

        Log.d("AttackSurfaceManager", "Network vulnerabilities: $vulnerabilities")
        return vulnerabilities
    }

    fun analyzeDeviceAttackSurface(): List<String> {
        val vulnerabilities = mutableListOf<String>()
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) {
            vulnerabilities.add("Device OS outdated")
        }
        // Add root detection, open debug ports, etc.
        return vulnerabilities
    }

    fun getFullAttackSurface(context: Context): List<String> {
        val allVulns = mutableListOf<String>()
        allVulns.addAll(analyzeDeviceAttackSurface())
        allVulns.addAll(analyzeNetworkAttackSurface(context))
        return allVulns
    }
}
