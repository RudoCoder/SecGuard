package com.example.secguard.security

import android.util.Log

object VmdrEngine {

    fun runEndToEndScan(): List<XdrEvent> {
        val xdrEvents = mutableListOf<XdrEvent>()

        // 1. Attack Surface Analysis
        val attackSurfaceVulns = AttackSurfaceManager.getFullAttackSurface(SecGuardApp.appContext)
        attackSurfaceVulns.forEach {
            xdrEvents.add(
                XdrEvent(
                    type = "AttackSurface",
                    source = "Device",
                    details = it,
                    severity = "High" // High = Orange
                )
            )
        }

        // 2. Vulnerability Scanning
        val systemVulns = VulnerabilityScanner.fullSystemScan()
        systemVulns.forEach {
            xdrEvents.add(
                XdrEvent(
                    type = "VulnerabilityScan",
                    source = "System",
                    details = it,
                    severity = "Medium" // Medium = Orange
                )
            )
        }

        // 3a. CVE Lookup (actively call lookup)
        CVELookup.getAllHighSeverityCVEs().forEach { cveEntry ->
            val entry = CVELookup.lookup(cveEntry.cveId)
            entry?.let { e ->
                xdrEvents.add(
                    XdrEvent(
                        type = "CVE",
                        source = "CVE DB",
                        details = "${e.cveId}: ${e.description}",
                        severity = e.severity // High = Red
                    )
                )
            }
        }

        // 3b. CSSV Lookup (actively call lookup)
        CSSVLookup.getAllHighSeverityCSSVs().forEach { cssvEntry ->
            val entry = CSSVLookup.lookup(cssvEntry.id)
            entry?.let { e ->
                xdrEvents.add(
                    XdrEvent(
                        type = "CSSV",
                        source = "CSSV DB",
                        details = "${e.id} (${e.software}): ${e.description}",
                        severity = e.severity // High = Red
                    )
                )
            }
        }

        // 4. Log all XDR events
        xdrEvents.forEach { XdrEventModels.logEvent(it) }

        // 5. Correlate threats
        val criticalEvents = ThreatCorrelationManager.correlateAndPrioritizeEvents(xdrEvents)

        // 6. Automated Remediation based on severity
        criticalEvents.forEach { AutoActionManager.executeAction(it) }

        Log.d("VmdrEngine", "End-to-End scan completed with ${criticalEvents.size} critical events")
        return criticalEvents
    }
}
