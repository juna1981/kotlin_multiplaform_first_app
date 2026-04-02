package com.example.myfirtsapp.ui.statistics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.myfirtsapp.localization.AppStrings
import com.example.myfirtsapp.model.DownloadType
import com.example.myfirtsapp.model.StatisticsSnapshot

@Composable
fun StatisticsScreen(
    strings: AppStrings,
    statistics: StatisticsSnapshot,
    modifier: Modifier = Modifier,
) {
    BoxWithConstraints(modifier = modifier) {
        val minCardWidth = if (maxWidth < 840.dp) 220.dp else 260.dp
        val maxDownloads = statistics.bookDownloads.maxOfOrNull { it.count } ?: 1

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minCardWidth),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = androidx.compose.foundation.layout.PaddingValues(24.dp),
        ) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                ElevatedCard(shape = MaterialTheme.shapes.large) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                    ) {
                        Text(
                            text = strings.statisticsTitle,
                            style = MaterialTheme.typography.headlineMedium.copy(
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold,
                            ),
                        )
                        Text(
                            text = strings.statisticsSubtitle,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(top = 8.dp),
                        )
                        Row(
                            modifier = Modifier.padding(top = 18.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            MetricPill(
                                label = strings.activeUserLabel(statistics.activeUser),
                            )
                            MetricPill(
                                label = strings.languageName(statistics.currentLanguage),
                            )
                        }
                    }
                }
            }

            item {
                MetricCard(
                    title = strings.totalDownloadsMetric,
                    value = statistics.totalDownloads.toString(),
                    supporting = strings.downloadCountLabel(statistics.totalDownloads),
                )
            }
            item {
                MetricCard(
                    title = strings.lightweightDownloadsMetric,
                    value = statistics.lightweightDownloads.toString(),
                    supporting = strings.downloadTypeLabel(DownloadType.LIGHTWEIGHT),
                )
            }
            item {
                MetricCard(
                    title = strings.fullDownloadsMetric,
                    value = statistics.fullDownloads.toString(),
                    supporting = strings.downloadTypeLabel(DownloadType.FULL),
                )
            }
            item {
                MetricCard(
                    title = strings.loginCountMetric,
                    value = statistics.loginCount.toString(),
                    supporting = strings.downloadCountLabel(statistics.loginCount),
                )
            }
            item {
                MetricCard(
                    title = strings.currentLanguageMetric,
                    value = strings.languageName(statistics.currentLanguage),
                    supporting = strings.languageLabel,
                )
            }
            item {
                MetricCard(
                    title = strings.activeUserMetric,
                    value = strings.activeUserLabel(statistics.activeUser),
                    supporting = strings.profileLabel,
                )
            }
            item {
                MetricCard(
                    title = strings.lastDownloadedBookMetric,
                    value = strings.lastDownloadedBookLabel(statistics.lastDownloadedBookTitle),
                    supporting = strings.booksLabel,
                )
            }
            item {
                MetricCard(
                    title = strings.simulatedErrorsMetric,
                    value = statistics.simulatedErrors.toString(),
                    supporting = strings.lastErrorLabel(statistics.lastErrorMessage),
                )
            }
            item(span = { GridItemSpan(maxLineSpan) }) {
                ElevatedCard(shape = MaterialTheme.shapes.large) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                    ) {
                        Text(
                            text = strings.downloadsByBookTitle,
                            style = MaterialTheme.typography.titleLarge,
                        )
                        Spacer(Modifier.height(18.dp))
                        statistics.bookDownloads.forEach { stat ->
                            Column(modifier = Modifier.padding(bottom = 14.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Text(
                                        text = stat.title,
                                        style = MaterialTheme.typography.titleMedium,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        modifier = Modifier.weight(1f),
                                    )
                                    Spacer(Modifier.width(12.dp))
                                    Text(
                                        text = strings.downloadCountLabel(stat.count),
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                                LinearProgressIndicator(
                                    progress = { stat.count.toFloat() / maxDownloads.toFloat() },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(top = 10.dp),
                                )
                            }
                        }
                    }
                }
            }
            item(span = { GridItemSpan(maxLineSpan) }) {
                MetricCard(
                    title = strings.lastErrorMetric,
                    value = strings.lastErrorLabel(statistics.lastErrorMessage),
                    supporting = "${strings.simulatedErrorsMetric}: ${statistics.simulatedErrors}",
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }
    }
}

@Composable
private fun MetricCard(
    title: String,
    value: String,
    supporting: String,
    modifier: Modifier = Modifier,
) {
    ElevatedCard(
        modifier = modifier,
        shape = MaterialTheme.shapes.large,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
            )
            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                ),
                modifier = Modifier.padding(top = 10.dp),
            )
            Text(
                text = supporting,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 8.dp),
            )
        }
    }
}

@Composable
private fun MetricPill(label: String) {
    Surface(
        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
        shape = MaterialTheme.shapes.medium,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
        )
    }
}
