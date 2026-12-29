package com.kaveh.app.presentation.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.kaveh.app.presentation.designsystem.theme.withTnum
import java.text.NumberFormat
import java.util.Locale

/**
 * Visual horizontal comparison bar for accounting breakdown
 * (e.g., Cash/Bank vs 3-Way Offset, Debit vs Credit).
 * Safe against division-by-zero with zero-proportion fallback.
 */
@Composable
fun KavehBalanceBar(
    firstValue: Long,
    secondValue: Long,
    firstLabel: String,
    secondLabel: String,
    firstColor: Color,
    secondColor: Color,
    modifier: Modifier = Modifier
) {
    val total = firstValue + secondValue
    val firstRatio = if (total > 0L) {
        (firstValue.toFloat() / total.toFloat()).coerceIn(0.05f, 0.95f)
    } else {
        0.5f
    }
    val secondRatio = 1f - firstRatio

    val numberFormat = NumberFormat.getNumberInstance(Locale.US)
    val formattedFirst = numberFormat.format(firstValue)
    val formattedSecond = numberFormat.format(secondValue)

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer,
            contentColor = MaterialTheme.colorScheme.onSurface
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 0.dp,
            pressedElevation = 0.dp,
            focusedElevation = 0.dp,
            hoveredElevation = 0.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Label and Value Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = firstLabel,
                        style = MaterialTheme.typography.labelMedium,
                        color = firstColor
                    )
                    Text(
                        text = formattedFirst,
                        style = MaterialTheme.typography.titleMedium.withTnum(),
                        color = firstColor
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = secondLabel,
                        style = MaterialTheme.typography.labelMedium,
                        color = secondColor
                    )
                    Text(
                        text = formattedSecond,
                        style = MaterialTheme.typography.titleMedium.withTnum(),
                        color = secondColor
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Proportional Progress Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(MaterialTheme.colorScheme.surfaceContainerHigh)
            ) {
                Box(
                    modifier = Modifier
                        .weight(firstRatio)
                        .fillMaxHeight()
                        .background(firstColor)
                )
                Box(
                    modifier = Modifier
                        .weight(secondRatio)
                        .fillMaxHeight()
                        .background(secondColor)
                )
            }
        }
    }
}
