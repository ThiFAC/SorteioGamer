package com.example.sorteiogamer.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.sorteiogamer.ui.theme.NeonCyan

private val PLATAFORMAS = listOf(
    "PC", "PlayStation", "Xbox", "Nintendo Switch", "Mobile", "Outro"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormularioJogoScreen(
    jogoId: Long,
    onSalvar: () -> Unit,
    onCancelar: () -> Unit
) {
    var nome by remember { mutableStateOf("") }
    var plataforma by remember { mutableStateOf("") }
    var genero by remember { mutableStateOf("") }
    var capaUri by remember { mutableStateOf<String?>(null) }
    var expandido by remember { mutableStateOf(false) }

    val nomeInvalido = nome.isNotEmpty() && nome.trim().length < 3

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        if (jogoId == 0L) "Novo Jogo" else "Editar Jogo",
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onCancelar) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Voltar")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = NeonCyan
                )
            )
        }
    ) { padding ->
        Column(
            Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // Seletor de capa
            Text(
                "Capa do jogo",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            SeletorCapa(
                capaUri = capaUri,
                onCapaEscolhida = { capaUri = it }
            )

            // Nome
            OutlinedTextField(
                value = nome,
                onValueChange = { nome = it },
                label = { Text("Nome do jogo *") },
                placeholder = { Text("Ex.: Hollow Knight") },
                singleLine = true,
                isError = nomeInvalido,
                supportingText = {
                    if (nomeInvalido) {
                        Text("Mínimo de 3 caracteres")
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )

            // Plataforma
            ExposedDropdownMenuBox(
                expanded = expandido,
                onExpandedChange = { expandido = !expandido }
            ) {
                OutlinedTextField(
                    value = plataforma,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Plataforma *") },
                    placeholder = { Text("Selecione") },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandido)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor()
                )
                ExposedDropdownMenu(
                    expanded = expandido,
                    onDismissRequest = { expandido = false }
                ) {
                    PLATAFORMAS.forEach { p ->
                        DropdownMenuItem(
                            text = { Text(p) },
                            onClick = {
                                plataforma = p
                                expandido = false
                            }
                        )
                    }
                }
            }

            // Gênero
            OutlinedTextField(
                value = genero,
                onValueChange = { genero = it },
                label = { Text("Gênero *") },
                placeholder = { Text("Ex.: Metroidvania, RPG, FPS") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(8.dp))

            Button(
                onClick = onSalvar,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = NeonCyan,
                    contentColor = Color(0xFF00131A)
                )
            ) {
                Text(
                    if (jogoId == 0L) "SALVAR JOGO" else "SALVAR ALTERAÇÕES",
                    fontWeight = FontWeight.Bold
                )
            }

            Text(
                "* Campos obrigatórios.",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}