package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.data.model.KeyboardFontStyle
import com.example.data.model.ThemeMode

private val BayanMaterialShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(26.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

private fun c(argb: Int): Color = Color(argb)

@Composable
fun BayanTheme(
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    customAccentColor: Color? = null,
    fontStyle: KeyboardFontStyle = KeyboardFontStyle.CAIRO,
    content: @Composable () -> Unit
) {
    val context = LocalContext.current
    // Follow Buddy's palette (accent/mode/surface) so keyboard settings match the app.
    app.buddy.assistant.Theme.load(context)
    val buddyDark = app.buddy.assistant.Ui.DARK
    val useDark = when (themeMode) {
        ThemeMode.DARK -> true
        ThemeMode.LIGHT -> false
        ThemeMode.SYSTEM, ThemeMode.CUSTOM -> buddyDark
    }

    val accent = customAccentColor ?: c(app.buddy.assistant.Ui.ACCENT)
    val onAccent = c(app.buddy.assistant.Ui.ON_ACCENT)
    val bg = c(app.buddy.assistant.Ui.BG)
    val card = c(app.buddy.assistant.Ui.CARD)
    val card2 = c(app.buddy.assistant.Ui.CARD2)
    val text = c(app.buddy.assistant.Ui.TEXT)
    val text2 = c(app.buddy.assistant.Ui.TEXT2)
    val muted = c(app.buddy.assistant.Ui.MUTED)
    val outline = c(app.buddy.assistant.Ui.OUTLINE)
    val line = c(app.buddy.assistant.Ui.LINE)
    val err = c(app.buddy.assistant.Ui.ERR)
    val errSoft = c(app.buddy.assistant.Ui.ERR_SOFT)
    val accentSoft = c(app.buddy.assistant.Ui.ACCENT_SOFT)

    val base = if (useDark) darkColorScheme() else lightColorScheme()
    val colorScheme = base.copy(
        primary = accent,
        onPrimary = onAccent,
        primaryContainer = accentSoft,
        onPrimaryContainer = text,
        secondary = accent,
        onSecondary = onAccent,
        secondaryContainer = card2,
        onSecondaryContainer = text,
        tertiary = accent,
        onTertiary = onAccent,
        tertiaryContainer = card2,
        onTertiaryContainer = text,
        background = bg,
        onBackground = text,
        surface = card,
        onSurface = text,
        surfaceVariant = card2,
        onSurfaceVariant = muted,
        outline = outline,
        outlineVariant = line,
        error = err,
        onError = if (err.luminance() > 0.45f) Color(0xFF1A1714) else Color.White,
        errorContainer = errSoft,
        onErrorContainer = text
    )

    val fontFamily = fontFamilyFor(fontStyle)
    CompositionLocalProvider(LocalBayanFontFamily provides fontFamily) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = appTypography(fontFamily),
            shapes = BayanMaterialShapes,
            content = content
        )
    }
}
