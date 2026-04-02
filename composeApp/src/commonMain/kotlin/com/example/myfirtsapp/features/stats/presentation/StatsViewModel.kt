package com.example.myfirtsapp.features.stats.presentation

import cafe.adriel.voyager.core.model.ScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import com.example.myfirtsapp.features.stats.domain.model.AppStats
import com.example.myfirtsapp.features.stats.domain.repository.StatsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class StatsViewModel(
    statsRepository: StatsRepository,
) : ScreenModel {

    val stats: StateFlow<AppStats> = statsRepository.getStats()
        .stateIn(
            scope = screenModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = AppStats()
        )
}
