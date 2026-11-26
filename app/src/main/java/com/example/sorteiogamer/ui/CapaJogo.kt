package com.example.sorteiogamer.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

/**
 * Exibe a capa do jogo.
 * Se não houver imagem, mostra um ícone de controle de videogame como placeholder.
 */
@Composable
fun CapaJogo(
    capaUri: String?,
    modifier: Modifier = Modifier,
    tamanho: Dp = 56.dp,
    raio: Dp = 10.dp
) {
    val forma = RoundedCornerShape(raio)

    Box(
        modifier = modifier
            .size(tamanho)
            .clip(forma)
            .background(MaterialTheme.colorScheme.surfaceVariant),
        contentAlignment = Alignment.Center
    ) {
        if (capaUri.isNullOrBlank()) {
            Icon(
                Icons.Default.SportsEsports,
                contentDescription = "Sem capa",
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(tamanho * 0.5f)
            )
        } else {
            AsyncImage(
                model = capaUri,
                contentDescription = "Capa do jogo",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}