package com.ilhamzale.memorabilia.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

/**
 * Pie chart component displaying category distribution
 */
@Composable
fun PieChart(
    data: Map<String, Int>,
    modifier: Modifier = Modifier,
    showLegend: Boolean = true
) {
    if (data.isEmpty()) {
        Box(
            modifier = modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                "Belum ada data",
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        return
    }

    val total = data.values.sum()
    val categoryColorMap = buildCategoryColorMap(data.keys.toList())
    
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Pie Chart Canvas
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            androidx.compose.foundation.Canvas(
                modifier = Modifier.fillMaxSize()
            ) {
                drawPieChart(data, total, categoryColorMap)
            }
        }

        // Legend
        if (showLegend) {
            PieChartLegend(
                data = data,
                total = total,
                categoryColorMap = categoryColorMap,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            )
        }
    }
}

/**
 * Draw pie chart on canvas
 */
private fun DrawScope.drawPieChart(
    data: Map<String, Int>,
    total: Int,
    categoryColorMap: Map<String, Color>
) {
    val center = Offset(size.width / 2, size.height / 2)
    val radius = minOf(size.width, size.height) / 2.5f

    var startAngle = -90f

    data.forEach { (category, count) ->
        val sweepAngle = (count.toFloat() / total) * 360f
        val color = categoryColorMap[category] ?: Color.Gray

        // Draw slice
        drawArc(
            color = color,
            startAngle = startAngle,
            sweepAngle = sweepAngle,
            useCenter = true,
            size = androidx.compose.ui.geometry.Size(radius * 2, radius * 2),
            topLeft = Offset(center.x - radius, center.y - radius)
        )

        // Draw slice border
        drawArc(
            color = Color.White,
            startAngle = startAngle,
            sweepAngle = sweepAngle,
            useCenter = true,
            size = androidx.compose.ui.geometry.Size(radius * 2, radius * 2),
            topLeft = Offset(center.x - radius, center.y - radius),
            style = Stroke(width = 2f)
        )

        startAngle += sweepAngle
    }
}

/**
 * Build color map for categories
 */
private fun buildCategoryColorMap(categoryNames: List<String>): Map<String, Color> {
    return categoryNames.associateWith { name ->
        when (name) {
            "Elektronik" -> Color(0xFF4CAF50)
            "Pakaian" -> Color(0xFF2196F3)
            "Furniture" -> Color(0xFFFFC107)
            "Kendaraan" -> Color(0xFFFF5722)
            "Buku" -> Color(0xFF9C27B0)
            "Koleksi" -> Color(0xFF00BCD4)
            "Olahraga" -> Color(0xFF8BC34A)
            "Aksesoris" -> Color(0xFFE91E63)
            else -> Color(0xFF9E9E9E) // Lainnya
        }
    }
}

/**
 * Legend component for pie chart
 */
@Composable
private fun PieChartLegend(
    data: Map<String, Int>,
    total: Int,
    categoryColorMap: Map<String, Color>,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            data.toList().forEach { (category, count) ->
                val percentage = ((count.toFloat() / total) * 100).toInt()
                val color = categoryColorMap[category] ?: Color.Gray

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .clip(CircleShape)
                            .background(color)
                    )
                    Text(
                        text = category,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = "$count item ($percentage%)",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.End
                    )
                }
            }
        }
    }
}
