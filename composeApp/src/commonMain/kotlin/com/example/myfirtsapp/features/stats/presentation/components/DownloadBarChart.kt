package com.example.myfirtsapp.features.stats.presentation.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.myfirtsapp.core.i18n.LocalStrings
import com.example.myfirtsapp.core.ui.theme.ChartBlue
import com.example.myfirtsapp.core.ui.theme.ChartGreen

/**
 * Gráfico de barras sencillo pintado con Canvas de Compose.
 * Muestra descargas ligeras vs completas.
 */
@Composable
fun DownloadBarChart(
    lightDownloads: Int,
    fullDownloads: Int,
    modifier: Modifier = Modifier,
) {
    val strings = LocalStrings.current
    val total = (lightDownloads + fullDownloads).coerceAtLeast(1).toFloat()

    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
        ) {
            val barWidth = size.width * 0.28f
            val maxBarHeight = size.height * 0.85f
            val gap = (size.width - 2 * barWidth) / 3f

            val lightHeight = (lightDownloads / total) * maxBarHeight
            val fullHeight = (fullDownloads / total) * maxBarHeight

            // Barra descargas ligeras (izquierda)
            val lightX = gap
            drawRoundRect(
                color = ChartBlue,
                topLeft = Offset(lightX, size.height - lightHeight),
                size = Size(barWidth, lightHeight),
                cornerRadius = CornerRadius(6f, 6f)
            )

            // Barra descargas completas (derecha)
            val fullX = gap * 2 + barWidth
            drawRoundRect(
                color = ChartGreen,
                topLeft = Offset(fullX, size.height - fullHeight),
                size = Size(barWidth, fullHeight),
                cornerRadius = CornerRadius(6f, 6f)
            )
        }

        // Leyenda
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            LegendItem(color = ChartBlue, label = "${strings.statsLightDownloads}: $lightDownloads")
            LegendItem(color = ChartGreen, label = "${strings.statsFullDownloads}: $fullDownloads")
        }
    }
}

@Composable
private fun LegendItem(color: Color, label: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Canvas(modifier = Modifier.size(12.dp)) {
            drawCircle(color = color)
        }
        Text(text = label, style = MaterialTheme.typography.labelSmall)
    }
}
