package com.example.myfirtsapp.features.stats.domain.model

data class AppStats(
    val totalDownloads: Int = 0,
    val lightDownloads: Int = 0,
    val fullDownloads: Int = 0,
    val downloadErrors: Int = 0,
    val sessionCount: Int = 0,
    val currentLanguage: String = "es",
    val storageUsedMb: Double = 0.0,
    val lastDownloadedBook: String? = null,
    val mostDownloadedBook: String? = null,
    val mostDownloadedCount: Int = 0,
)
