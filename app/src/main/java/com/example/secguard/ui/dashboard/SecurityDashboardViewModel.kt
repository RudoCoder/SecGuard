package com.example.secguard.ui.dashboard

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.secguard.data.XdrEvent
import com.example.secguard.security.XdrEventModels
import com.example.secguard.security.VmdrEngine
import com.example.secguard.core.PolicyEngine
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SecurityDashboardViewModel : ViewModel() {

    private val _events = MutableLiveData<List<XdrEvent>>()
    val events: LiveData<List<XdrEvent>> get() = _events

    init {
        // Start continuous updates of XDR events
        viewModelScope.launch(Dispatchers.IO) {
            while (true) {
                try {
                    // Run VMDR scan periodically
                    val criticalEvents = VmdrEngine.runEndToEndScan()

                    // Apply security policies
                    PolicyEngine.applyPoliciesToEvents(criticalEvents)

                    // Update LiveData for UI
                    val allEvents = XdrEventModels.getAllEvents()
                    _events.postValue(allEvents)

                } catch (e: Exception) {
                    e.printStackTrace()
                }

                delay(30_000) // refresh every 30 seconds
            }
        }
    }
}
