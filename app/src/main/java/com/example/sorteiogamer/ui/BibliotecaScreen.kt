package com.example.sorteiogamer.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Casino
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.sorteiogamer.ui.theme.NeonCyan
import com.example.sorteiogamer.ui.theme.NeonMagenta

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BibliotecaScreen(
    onNovoJogo: () -> Unit,
    onEditar: (Long) -> Unit,
    onIrParaSorteio: () -> Unit
) {
    val jogos = remember { jogosExemplo }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Minha Biblioteca", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = NeonCyan
                )
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onIrParaSorteio,
                containerColor = NeonMagenta,
                contentColor = Color.White,
                icon = { Icon(Icons.Default.Casino, contentDescription = null) },
                text = { Text("Sortear") }
            )
        }
    ) { padding ->
        Box(Modifier.padding(padding).fillMaxSize()) {

            LazyColumn(
                contentPadding = PaddingValues(16.dp, 8.dp, 16.dp, 96.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(jogos, key = { it.id }) { jogo ->
                    CardJogo(jogo = jogo, onEditar = { onEditar(jogo.id) })
                }
            }

            FloatingActionButton(
                onClick = onNovoJogo,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(16.dp),
                containerColor = NeonCyan,
                contentColor = Color(0xFF00131A)
            ) {
                Icon(Icons.Default.Add, "Adicionar jogo")
            }
        }
    }
}
@Composable
private fun CardJogo(jogo: JogoMock, onEditar: () -> Unit) {
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(
            Modifier.fillMaxWidth().padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CapaJogo(capaUri = jogo.capaUri, tamanho = 64.dp)

            Spacer(Modifier.width(12.dp))

            Checkbox(
                checked = jogo.jogado,
                onCheckedChange = { },
                colors = CheckboxDefaults.colors(checkedColor = NeonCyan)
            )

            Column(Modifier.weight(1f)) {
                Text(
                    jogo.nome,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    textDecoration = if (jogo.jogado) TextDecoration.LineThrough else null
                )
                Text(
                    "${jogo.plataforma} • ${jogo.genero}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (jogo.jogado) {
                    Text(
                        "Já jogado",
                        style = MaterialTheme.typography.labelSmall,
                        color = NeonCyan
                    )
                }
            }

            IconButton(onClick = onEditar) {
                Icon(
                    Icons.Default.Edit, "Editar",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            IconButton(onClick = { }) {
                Icon(
                    Icons.Default.Delete, "Excluir",
                    tint = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}