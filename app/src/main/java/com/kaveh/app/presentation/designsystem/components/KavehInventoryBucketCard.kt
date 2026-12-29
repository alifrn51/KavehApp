package com.kaveh.app.presentation.designsystem.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kaveh.app.domain.model.InventoryStage
import com.kaveh.app.presentation.designsystem.theme.LocalKavehColors
import com.kaveh.app.presentation.designsystem.theme.withTnum
import java.text.DecimalFormat

/**
 * 3-Stage Customer Inventory Stage Card (RAW_SHEET / FINISHED_GOOD / REUSABLE_SCRAP).
 * Flat styling with semantic color accents and selection support.
 */
@Composable
fun KavehInventoryBucketCard(
    stage: InventoryStage,
    stageTitle: String,
    quantity: Double,
    weightKg: Double,
    unitLabel: String,
    modifier: Modifier = Modifier,
    isSelected: Boolean = false,
    onClick: (() -> Unit)? = null
) {
    val extendedColors = LocalKavehColors.current
    val stageColor = when (stage) {
        InventoryStage.RAW_SHEET -> extendedColors.rawSheetSteel
        InventoryStage.FINISHED_GOOD -> extendedColors.finishedTeal
        InventoryStage.REUSABLE_SCRAP -> extendedColors.scrapAmber
        InventoryStage.PROCESS_LOSS -> extendedColors.lossError
    }

    val decimalFormat = DecimalFormat("#,##0.##")
    val formattedQty = decimalFormat.format(quantity)
    val formattedWeight = decimalFormat.format(weightKg)

    Card(
        onClick = onClick ?: {},
        enabled = onClick != null,
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) {
                stageColor.copy(alpha = 0.12f)
            } else {
                MaterialTheme.colorScheme.surfaceContainer
            },
            contentColor = MaterialTheme.colorScheme.onSurface
        ),
        border = if (isSelected) {
            BorderStroke(2.dp, stageColor)
        } else {
            BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        },
        elevation = CardDefaults.cardElevation(
            defaultElevation = 0.dp,
            pressedElevation = 0.dp,
            focusedElevation = 0.dp,
            hoveredElevation = 0.dp
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(40.dp)
                    .background(stageColor, shape = RoundedCornerShape(2.dp))
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stageTitle,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "$formattedQty $unitLabel",
                        style = MaterialTheme.typography.bodyLarge.withTnum(),
                        color = stageColor
                    )
                    Text(
                        text = "$formattedWeight kg",
                        style = MaterialTheme.typography.bodyMedium.withTnum(),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
