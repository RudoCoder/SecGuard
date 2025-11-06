package com.example.secguard.network

import android.util.Log
import com.example.secguard.data.XdrEvent
import com.example.secguard.security.XdrEventModels
import com.example.secguard.security.VmdrEngine
import com.example.secguard.core.AutoActionManager

object DnsInspector {

    fun inspectDnsQuery(domain: String): Boolean {
        val isMalicious = domain.endsWith(".mal") // example heuristic
        Log.d("DnsInspector", "DNS query $domain malicious: $isMalicious")

        if (isMalicious) {
            val event = XdrEvent(
                type = "DNS",
                source = domain,
                details = "Malicious DNS query detected",
                severity = "High" // Red
            )
            XdrEventModels.logEvent(event)
            VmdrEngine.runEndToEndScan()
            AutoActionManager.executeAction(event)
        }
        return isMalicious
    }
}
