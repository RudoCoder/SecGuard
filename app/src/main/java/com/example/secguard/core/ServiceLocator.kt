package com.example.secguard.core

import com.example.secguard.security.AttackSurfaceManager
import com.example.secguard.security.VmdrEngine
import com.example.secguard.security.VulnerabilityScanner
import com.example.secguard.security.CVELookup
import com.example.secguard.security.CSSVLookup
import com.example.secguard.security.XdrEventModels
import com.example.secguard.security.ThreatCorrelationManager
import com.example.secguard.AutoActionManager
import com.example.secguard.core.PolicyEngine

object ServiceLocator {

    // Direct references to singleton objects
    val attackSurfaceManager: AttackSurfaceManager = AttackSurfaceManager
    val vulnerabilityScanner: VulnerabilityScanner = VulnerabilityScanner
    val cveLookup: CVELookup = CVELookup
    val cssvLookup: CSSVLookup = CSSVLookup
    val xdrEventModels: XdrEventModels = XdrEventModels
    val threatCorrelationManager: ThreatCorrelationManager = ThreatCorrelationManager
    val autoActionManager: AutoActionManager = AutoActionManager
    val policyEngine: PolicyEngine = PolicyEngine
    val vmdrEngine: VmdrEngine = VmdrEngine

    /**
     * Retrieve a module by name (for dynamic access)
     */
    fun getService(serviceName: String): Any? {
        return when (serviceName) {
            "AttackSurfaceManager" -> attackSurfaceManager
            "VulnerabilityScanner" -> vulnerabilityScanner
            "CVELookup" -> cveLookup
            "CSSVLookup" -> cssvLookup
            "XdrEventModels" -> xdrEventModels
            "ThreatCorrelationManager" -> threatCorrelationManager
            "AutoActionManager" -> autoActionManager
            "PolicyEngine" -> policyEngine
            "VmdrEngine" -> vmdrEngine
            else -> null
        }
    }
}
