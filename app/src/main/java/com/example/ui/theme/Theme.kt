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
    app.buddy.assistant.KeyboardThemeBridge.load(context)
    val buddyDark = app.buddy.assistant.KeyboardThemeBridge.isDark()
    val useDark = when (themeMode) {
        ThemeMode.DARK -> true
        ThemeMode.LIGHT -> false
        ThemeMode.SYSTEM, ThemeMode.CUSTOM -> buddyDark
    }

    val accent = customAccentColor ?: c(app.buddy.assistant.KeyboardThemeBridge.accent())
    val onAccent = c(app.buddy.assistant.KeyboardThemeBridge.onAccent())
    val bg = c(app.buddy.assistant.KeyboardThemeBridge.bg())
    val card = c(app.buddy.assistant.KeyboardThemeBridge.card())
    val card2 = c(app.buddy.assistant.KeyboardThemeBridge.card2())
    val text = c(app.buddy.assistant.KeyboardThemeBridge.text())
    val text2 = c(app.buddy.assistant.KeyboardThemeBridge.text2())
    val muted = c(app.buddy.assistant.KeyboardThemeBridge.muted())
    val outline = c(app.buddy.assistant.KeyboardThemeBridge.outline())
    val line = c(app.buddy.assistant.KeyboardThemeBridge.line())
    val err = c(app.buddy.assistant.KeyboardThemeBridge.err())
    val errSoft = c(app.buddy.assistant.KeyboardThemeBridge.errSoft())
    val accentSoft = c(app.buddy.assistant.KeyboardThemeBridge.accentSoft())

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
