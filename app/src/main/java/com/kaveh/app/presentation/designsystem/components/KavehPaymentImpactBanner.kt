package com.kaveh.app.presentation.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kaveh.app.domain.model.PaymentDestination
import com.kaveh.app.presentation.designsystem.theme.LocalKavehColors
import com.kaveh.app.presentation.designsystem.theme.withTnum
import java.text.NumberFormat
import java.util.Locale

/**
 * Informational Banner illustrating the accounting impact of payments.
 * Explains 3-Way Offsets (EMPLOYEE/THIRD_PARTY) vs Direct Workshop Cash/Bank payments.
 */
@Composable
fun KavehPaymentImpactBanner(
    destination: PaymentDestination,
    amount: Long,
    titleText: String,
    impactDescription: String,
    modifier: Modifier = Modifier
) {
    val extendedColors = LocalKavehColors.current
    val is3WayOffset = destination == PaymentDestination.EMPLOYEE || destination == PaymentDestination.THIRD_PARTY
    val bannerColor = if (is3WayOffset) extendedColors.offsetIndigo else extendedColors.cashPositive

    val formattedAmount = NumberFormat.getNumberInstance(Locale.US).format(amount)

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = bannerColor.copy(alpha = 0.10f),
            contentColor = MaterialTheme.colorScheme.onSurface
        ),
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
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .background(bannerColor.copy(alpha = 0.2f), shape = RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (is3WayOffset) Icons.Rounded.SwapHoriz else Icons.Outlined.Info,
                    contentDescription = null,
                    tint = bannerColor,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = titleText,
                        style = MaterialTheme.typography.titleMedium,
                        color = bannerColor
                    )
                    Text(
                        text = formattedAmount,
                        style = MaterialTheme.typography.titleMedium.withTnum(),
                        color = bannerColor
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = impactDescription,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
