package com.kaveh.app.presentation.feature.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CloudOff
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.kaveh.app.R
import com.kaveh.app.core.util.JalaliDateHelper
import com.kaveh.app.presentation.designsystem.theme.LocalKavehColors
import com.kaveh.app.presentation.designsystem.theme.withTnum

/**
 * Flat Backup Status Banner displaying local or cloud backup metadata.
 * Uses Jalali date formatting with mandatory tnum typography.
 */
@Composable
fun DashboardBackupBanner(
    lastBackupEpochDay: Long?,
    lastBackupType: String?,
    modifier: Modifier = Modifier,
    onBackupClick: (() -> Unit)? = null
) {
    val extendedColors = LocalKavehColors.current
    val hasBackup = lastBackupEpochDay != null
    val accentColor = if (hasBackup) extendedColors.cashPositive else extendedColors.debtWarning

    Card(
        onClick = onBackupClick ?: {},
        enabled = onBackupClick != null,
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = accentColor.copy(alpha = 0.12f),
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
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Icon(
                    imageVector = if (hasBackup) Icons.Rounded.CloudDone else Icons.Outlined.CloudOff,
                    contentDescription = null,
                    tint = accentColor,
                    modifier = Modifier.size(28.dp)
                )

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(
                        text = stringResource(id = R.string.placeholder_settings_desc),
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    if (hasBackup && lastBackupEpochDay != null) {
                        val formattedDate = JalaliDateHelper.formatEpochDayToJalali(lastBackupEpochDay)
                        Text(
                            text = "$formattedDate (${lastBackupType ?: ""})",
                            style = MaterialTheme.typography.bodyMedium.withTnum(),
                            color = accentColor
                        )
                    } else {
                        Text(
                            text = stringResource(id = R.string.state_empty_desc),
                            style = MaterialTheme.typography.bodyMedium,
                            color = extendedColors.debtWarning
                        )
                    }
                }
            }
        }
    }
}
