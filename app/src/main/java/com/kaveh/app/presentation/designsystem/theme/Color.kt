package com.kaveh.app.presentation.designsystem.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

// Light Mode Core Palette
val PrimaryLight = Color(0xFF1E4D6B)
val OnPrimaryLight = Color(0xFFFFFFFF)
val PrimaryContainerLight = Color(0xFFD0E4F7)
val OnPrimaryContainerLight = Color(0xFF001D32)

val SecondaryLight = Color(0xFF51606F)
val OnSecondaryLight = Color(0xFFFFFFFF)

val BackgroundLight = Color(0xFFF8F9FA)
val OnBackgroundLight = Color(0xFF191C1E)

val SurfaceLight = Color(0xFFFCFCFF)
val OnSurfaceLight = Color(0xFF191C1E)

val SurfaceVariantLight = Color(0xFFDEE3EA)
val OnSurfaceVariantLight = Color(0xFF42474E)

// Dark Mode Core Palette (Zero Pure #000000)
val PrimaryDark = Color(0xFF7BB8DE)
val OnPrimaryDark = Color(0xFF003350)
val PrimaryContainerDark = Color(0xFF004B72)
val OnPrimaryContainerDark = Color(0xFFD0E4F7)

val SecondaryDark = Color(0xFFB8C8DA)
val OnSecondaryDark = Color(0xFF233240)

val BackgroundDark = Color(0xFF0F1419)
val OnBackgroundDark = Color(0xFFE2E2E6)

val SurfaceDark = Color(0xFF0F1419)
val OnSurfaceDark = Color(0xFFE2E2E6)

val SurfaceContainerLowDark = Color(0xFF151B22)
val SurfaceContainerDark = Color(0xFF1D242D)
val SurfaceContainerHighDark = Color(0xFF27303B)

val SurfaceVariantDark = Color(0xFF42474E)
val OnSurfaceVariantDark = Color(0xFFC2C7CF)

/**
 * Domain Semantic Tokens for Kaveh Accounting, Inventory, and Financial status
 */
@Immutable
data class KavehExtendedColors(
    val cashPositive: Color,
    val debtWarning: Color,
    val rawSheetSteel: Color,
    val finishedTeal: Color,
    val scrapAmber: Color,
    val lossError: Color,
    val offsetIndigo: Color,
)

val LightExtendedColors = KavehExtendedColors(
    cashPositive = Color(0xFF2E7D32),
    debtWarning = Color(0xFFC62828),
    rawSheetSteel = Color(0xFF455A64),
    finishedTeal = Color(0xFF00695C),
    scrapAmber = Color(0xFFE65100),
    lossError = Color(0xFFB71C1C),
    offsetIndigo = Color(0xFF283593)
)

val DarkExtendedColors = KavehExtendedColors(
    cashPositive = Color(0xFF81C784),
    debtWarning = Color(0xFFEF5350),
    rawSheetSteel = Color(0xFF90A4AE),
    finishedTeal = Color(0xFF4DB6AC),
    scrapAmber = Color(0xFFFFB74D),
    lossError = Color(0xFFE57373),
    offsetIndigo = Color(0xFF7986CB)
)

val LocalKavehColors = staticCompositionLocalOf { LightExtendedColors }
