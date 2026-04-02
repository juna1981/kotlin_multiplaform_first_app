package com.example.myfirtsapp.features.stats.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.koin.koinScreenModel
import com.example.myfirtsapp.core.i18n.LocalStrings
import com.example.myfirtsapp.core.ui.components.AppScaffold
import com.example.myfirtsapp.core.ui.components.DrawerItem
import com.example.myfirtsapp.features.stats.presentation.components.DownloadBarChart
import com.example.myfirtsapp.features.stats.presentation.components.StatsCard

data object StatsScreen : Screen {
    @Composable
    override fun Content() {
        val viewModel: StatsViewModel = koinScreenModel()
        val strings = LocalStrings.current
        val stats by viewModel.stats.collectAsState()

        AppScaffold(
            title = strings.statsTitle,
            currentDrawerItem = DrawerItem.Stats
        ) { padding ->
            LazyColumn(
                contentPadding = PaddingValues(
                    top = padding.calculateTopPadding() + 16.dp,
                    bottom = padding.calculateBottomPadding() + 16.dp,
                    start = 16.dp,
                    end = 16.dp
                ),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                // Gráfico de barras
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                "${strings.statsLightDownloads} vs ${strings.statsFullDownloads}",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(Modifier.height(12.dp))
                            DownloadBarChart(
                                lightDownloads = stats.lightDownloads,
                                fullDownloads = stats.fullDownloads,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // Cards de métricas
                item {
                    StatsCard(
                        icon = Icons.Default.Download,
                        title = strings.statsTotalDownloads,
                        value = stats.totalDownloads.toString()
                    )
                }
                item {
                    StatsCard(
                        icon = Icons.Default.Star,
                        title = strings.statsMostDownloaded,
                        value = if (stats.mostDownloadedBook != null)
                            "${stats.mostDownloadedBook} (${stats.mostDownloadedCount})"
                        else strings.statsNoData
                    )
                }
                item {
                    StatsCard(
                        icon = Icons.Default.Error,
                        title = strings.statsDownloadErrors,
                        value = stats.downloadErrors.toString()
                    )
                }
                item {
                    StatsCard(
                        icon = Icons.Default.Login,
                        title = strings.statsSessions,
                        value = stats.sessionCount.toString()
                    )
                }
                item {
                    StatsCard(
                        icon = Icons.Default.Language,
                        title = strings.statsCurrentLanguage,
                        value = if (stats.currentLanguage == "en") strings.languageEnglish else strings.languageSpanish
                    )
                }
                item {
                    StatsCard(
                        icon = Icons.Default.Storage,
                        title = strings.statsStorageUsed,
                        value = "${"%.1f".format(stats.storageUsedMb)} ${strings.mbUnit}"
                    )
                }
                item {
                    StatsCard(
                        icon = Icons.Default.BookmarkAdded,
                        title = strings.statsLastDownloaded,
                        value = stats.lastDownloadedBook ?: strings.statsNoData
                    )
                }
            }
        }
    }
}
