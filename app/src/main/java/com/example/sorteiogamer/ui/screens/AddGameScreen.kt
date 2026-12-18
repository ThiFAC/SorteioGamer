package com.example.sorteiogamer.ui.screens

import android.content.Intent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.sorteiogamer.data.GAME_GENRES
import com.example.sorteiogamer.ui.GameViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddGameScreen(
    viewModel: GameViewModel,
    onSaved: () -> Unit,
    onCancel: () -> Unit
) {
    var title by rememberSaveable { mutableStateOf("") }
    var genre by rememberSaveable { mutableStateOf("") }
    var rating by rememberSaveable { mutableStateOf(3) }
    var coverUri by rememberSaveable { mutableStateOf<String?>(null) }
    var showErrors by rememberSaveable { mutableStateOf(false) }
    var genreMenuExpanded by remember { mutableStateOf(false) }

    val context = LocalContext.current

    // Seletor de imagens do sistema (sem permissão de runtime)
    val pickImage = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            runCatching {
                context.contentResolver.takePersistableUriPermission(
                    uri,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION
                )
            }
            coverUri = uri.toString()
        }
    }

    val titleInvalid = title.trim().length < 2
    val genreInvalid = genre.isBlank()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Novo jogo") },
                navigationIcon = {
                    IconButton(onClick = onCancel) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Nome do jogo") },
                placeholder = { Text("Ex.: The Legend of Zelda") },
                singleLine = true,
                isError = showErrors && titleInvalid,
                supportingText = if (showErrors && titleInvalid) {
                    { Text("Informe o nome do jogo (mínimo 2 caracteres)") }
                } else null,
                modifier = Modifier.fillMaxWidth()
            )

            ExposedDropdownMenuBox(
                expanded = genreMenuExpanded,
                onExpandedChange = { genreMenuExpanded = it }
            ) {
                OutlinedTextField(
                    value = genre,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Gênero") },
                    placeholder = { Text("Selecione o gênero") },
                    isError = showErrors && genreInvalid,
                    supportingText = if (showErrors && genreInvalid) {
                        { Text("Selecione um gênero") }
                    } else null,
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = genreMenuExpanded)
                    },
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = genreMenuExpanded,
                    onDismissRequest = { genreMenuExpanded = false }
                ) {
                    GAME_GENRES.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option) },
                            onClick = {
                                genre = option
                                genreMenuExpanded = false
                            }
                        )
                    }
                }
            }

            Column {
                Text("Nota", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(4.dp))
                Row {
                    (1..5).forEach { value ->
                        Text(
                            text = if (value <= rating) "★" else "☆",
                            fontSize = 40.sp,
                            color = if (value <= rating) Color(0xFFFFB300)
                            else MaterialTheme.colorScheme.outline,
                            modifier = Modifier
                                .clickable { rating = value }
                                .padding(horizontal = 4.dp)
                        )
                    }
                }
                Text(
                    text = "$rating de 5 estrelas",
                    style = MaterialTheme.typography.bodySmall
                )
            }

            OutlinedButton(
                onClick = { pickImage.launch(arrayOf("image/*")) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Filled.Add, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(if (coverUri == null) "Escolher capa" else "Trocar capa")
            }

            val currentCover = coverUri
            if (currentCover != null) {
                AsyncImage(
                    model = currentCover,
                    contentDescription = "Pré-visualização da capa",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                        .clip(RoundedCornerShape(12.dp))
                )
            }

            Spacer(Modifier.height(8.dp))

            Button(
                onClick = {
                    showErrors = true
                    if (!titleInvalid && !genreInvalid) {
                        viewModel.addGame(
                            title = title,
                            genre = genre,
                            rating = rating,
                            coverUri = coverUri
                        )
                        onSaved()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            ) {
                Text("Salvar", fontSize = 16.sp)
            }

            TextButton(
                onClick = onCancel,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Cancelar")
            }

            Spacer(Modifier.height(8.dp))
        }
    }
}