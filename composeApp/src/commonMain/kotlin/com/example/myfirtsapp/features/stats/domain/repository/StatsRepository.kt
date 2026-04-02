package com.example.myfirtsapp.features.stats.domain.repository

import com.example.myfirtsapp.features.stats.domain.model.AppStats
import kotlinx.coroutines.flow.Flow

interface StatsRepository {
    fun getStats(): Flow<AppStats>
}
