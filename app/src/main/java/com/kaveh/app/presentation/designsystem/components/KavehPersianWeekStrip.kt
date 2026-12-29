package com.kaveh.app.presentation.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.ui.unit.dp
import com.kaveh.app.domain.model.AttendanceStatus
import com.kaveh.app.presentation.designsystem.theme.LocalKavehColors
import com.kaveh.app.presentation.designsystem.theme.withTnum

data class KavehWeekDayItem(
    val epochDay: Long,
    val dayLabel: String, // e.g. "ش", "ی", "د", "س", "چ", "پ", "ج"
    val dayNumber: Int,   // e.g. 15
    val status: AttendanceStatus = AttendanceStatus.PRESENT,
    val isSelected: Boolean = false
)

/**
 * Saturday–Friday Persian Jalali Week Selector Strip.
 * Renders 7 week days with day numbers in tnum, status indicator dots, and manual selection.
 */
@Composable
fun KavehPersianWeekStrip(
    days: List<KavehWeekDayItem>,
    modifier: Modifier = Modifier,
    onDaySelected: (KavehWeekDayItem) -> Unit = {}
) {
    val extendedColors = LocalKavehColors.current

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
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            days.forEach { dayItem ->
                val statusColor = when (dayItem.status) {
                    AttendanceStatus.PRESENT -> extendedColors.cashPositive
                    AttendanceStatus.ABSENT -> extendedColors.lossError
                    AttendanceStatus.LEAVE_PAID -> extendedColors.scrapAmber
                    AttendanceStatus.LEAVE_UNPAID -> extendedColors.debtWarning
                    AttendanceStatus.HOLIDAY -> extendedColors.offsetIndigo
                }

                val backgroundColor = if (dayItem.isSelected) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.surfaceContainerLow
                }

                val textColor = if (dayItem.isSelected) {
                    MaterialTheme.colorScheme.onPrimary
                } else {
                    MaterialTheme.colorScheme.onSurface
                }

                Column(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(backgroundColor)
                        .clickable { onDaySelected(dayItem) }
                        .padding(vertical = 8.dp, horizontal = 10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = dayItem.dayLabel,
                        style = MaterialTheme.typography.labelMedium,
                        color = if (dayItem.isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = dayItem.dayNumber.toString(),
                        style = MaterialTheme.typography.titleMedium.withTnum(),
                        color = textColor
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Box(
                        modifier = Modifier
                            .size(6.dp)
                            .background(
                                color = if (dayItem.isSelected) MaterialTheme.colorScheme.onPrimary else statusColor,
                                shape = CircleShape
                            )
                    )
                }
            }
        }
    }
}
