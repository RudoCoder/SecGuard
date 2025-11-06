package com.example.secguard.ui.threats

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.secguard.data.repository.ThreatIntelRepository
import com.example.secguard.data.source.local.entity.ThreatIntelEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class ThreatsViewModel(
    private val repository: ThreatIntelRepository = ThreatIntelRepository.getInstance()
) : ViewModel() {

    // Expose reactive Flow as StateFlow for UI
    val allThreats: StateFlow<List<ThreatIntelEntity>> =
        repository.getAllThreatsFlow()
            .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
}
