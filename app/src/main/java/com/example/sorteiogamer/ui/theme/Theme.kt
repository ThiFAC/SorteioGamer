package com.example.sorteiogamer.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val NeonCyan = Color(0xFF00E5FF)
val NeonMagenta = Color(0xFFFF2E88)
val NeonPurple = Color(0xFF9D4EDD)
val FundoEscuro = Color(0xFF0B0E14)
val SuperficieEscura = Color(0xFF151A24)
val TextoClaro = Color(0xFFE8ECF3)

private val EsquemaEscuro = darkColorScheme(
    primary = NeonCyan,
    onPrimary = Color(0xFF00131A),
    secondary = NeonMagenta,
    onSecondary = Color(0xFFFFFFFF),
    tertiary = NeonPurple,
    background = FundoEscuro,
    onBackground = TextoClaro,
    surface = SuperficieEscura,
    onSurface = TextoClaro,
    surfaceVariant = Color(0xFF1E2533),
    onSurfaceVariant = Color(0xFFB0B8C8),
    error = Color(0xFFFF5370)
)

@Composable
fun SorteioGamerTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = EsquemaEscuro,
        content = content
    )
}