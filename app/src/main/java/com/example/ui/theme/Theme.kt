package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = TrophyGold,
    onPrimary = BaseballNavyDark,
    primaryContainer = BaseballNavyLight,
    onPrimaryContainer = TrophyGoldLight,
    secondary = SeamRedLight,
    onSecondary = Color.White,
    secondaryContainer = SeamRed,
    onSecondaryContainer = Color.White,
    tertiary = FieldGreen,
    onTertiary = Color.White,
    background = BaseballNavyDark,
    onBackground = BallWhite,
    surface = BaseballNavy,
    onSurface = BallWhite,
    surfaceVariant = BaseballCardBg,
    onSurfaceVariant = SlateMuted,
    outline = BaseballCardStroke
)

private val LightColorScheme = lightColorScheme(
    primary = BaseballNavy,
    onPrimary = Color.White,
    primaryContainer = TrophyGoldLight,
    onPrimaryContainer = BaseballNavyDark,
    secondary = SeamRed,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFCDD2),
    onSecondaryContainer = Color(0xFFB71C1C),
    tertiary = FieldGreenDark,
    onTertiary = Color.White,
    background = Color(0xFFF1F5F9),
    onBackground = DarkText,
    surface = Color.White,
    onSurface = DarkText,
    surfaceVariant = Color(0xFFE2E8F0),
    onSurfaceVariant = Color(0xFF475569),
    outline = Color(0xFFCBD5E1)
)

@Composable
fun DiamondTriviaTheme(
    darkTheme: Boolean = true, // Default to immersive dark stadium theme
    dynamicColor: Boolean = false, // Keep signature baseball aesthetic
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}
