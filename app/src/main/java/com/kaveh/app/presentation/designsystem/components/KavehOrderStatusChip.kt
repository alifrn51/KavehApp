package com.kaveh.app.presentation.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.kaveh.app.domain.model.InvoiceStatus
import com.kaveh.app.domain.model.OrderStatus
import com.kaveh.app.presentation.designsystem.theme.LocalKavehColors

/**
 * Semantic Chip for WorkOrder lifecycle status (DRAFT, CONFIRMED, DELIVERED, CANCELLED).
 */
@Composable
fun KavehOrderStatusChip(
    status: OrderStatus,
    statusTitle: String,
    modifier: Modifier = Modifier
) {
    val extendedColors = LocalKavehColors.current
    val chipColor = when (status) {
        OrderStatus.DRAFT -> MaterialTheme.colorScheme.onSurfaceVariant
        OrderStatus.CONFIRMED -> extendedColors.finishedTeal
        OrderStatus.DELIVERED -> extendedColors.cashPositive
        OrderStatus.CANCELLED -> extendedColors.lossError
    }

    KavehBaseChip(
        title = statusTitle,
        color = chipColor,
        modifier = modifier
    )
}

/**
 * Semantic Chip for Invoice financial status (ISSUED, PAID, PARTIALLY_PAID, CANCELLED).
 */
@Composable
fun KavehInvoiceStatusChip(
    status: InvoiceStatus,
    statusTitle: String,
    modifier: Modifier = Modifier
) {
    val extendedColors = LocalKavehColors.current
    val chipColor = when (status) {
        InvoiceStatus.ISSUED -> MaterialTheme.colorScheme.primary
        InvoiceStatus.PARTIALLY_PAID -> extendedColors.scrapAmber
        InvoiceStatus.PAID -> extendedColors.cashPositive
        InvoiceStatus.CANCELLED -> extendedColors.lossError
    }

    KavehBaseChip(
        title = statusTitle,
        color = chipColor,
        modifier = modifier
    )
}

@Composable
private fun KavehBaseChip(
    title: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .background(
                color = color.copy(alpha = 0.15f),
                shape = RoundedCornerShape(16.dp)
            )
            .padding(horizontal = 12.dp, vertical = 4.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.labelMedium,
            color = color
        )
    }
}
