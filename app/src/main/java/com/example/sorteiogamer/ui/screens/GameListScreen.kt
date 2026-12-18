package com.example.sorteiogamer.ui.screens

import android.text.format.DateUtils
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.sorteiogamer.data.Game
import com.example.sorteiogamer.ui.GameViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameListScreen(
    viewModel: GameViewModel,
    onCreateGame: () -> Unit
) {
    val games by viewModel.games.collectAsState()
    val recentGames by viewModel.recentGames.collectAsState()
    val drawnGame by viewModel.drawnGame.collectAsState()
    val message by viewModel.message.collectAsState()

    val snackbarHostState = remember { SnackbarHostState() }
    var gameToDelete by remember { mutableStateOf<Game?>(null) }

    LaunchedEffect(message) {
        message?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearMessage()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Meus jogos") })
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onCreateGame,
                modifier =Modifier.padding(bottom = 80.dp),
                icon = { Icon(Icons.Filled.Add, contentDescription = null) },
                text = { Text("Novo jogo") }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            if (games.isEmpty()) {
                EmptyState()
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    if (recentGames.isNotEmpty()) {
                        item { SectionTitle("Últimos jogos jogados") }
                        items(recentGames, key = { "recente-${it.id}" }) { game ->
                            GameCard(game = game, onDelete = { gameToDelete = game })
                        }
                        item { Spacer(Modifier.height(8.dp)) }
                    }

                    item { SectionTitle("Todos os jogos (${games.size})") }
                    items(games, key = { it.id }) { game ->
                        GameCard(game = game, onDelete = { gameToDelete = game })
                    }
                }

                Button(
                    onClick = { viewModel.drawRandomGame() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 12.dp, end = 12.dp, bottom = 16.dp)
                        .height(56.dp)
                ) {
                    Icon(Icons.Filled.PlayArrow, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Sortear jogo", fontSize = 18.sp)
                }
            }
        }
    }

    // Diálogo com o resultado do sorteio
    val drawn = drawnGame
    if (drawn != null) {
        AlertDialog(
            onDismissRequest = { viewModel.clearDrawnGame() },
            title = { Text("Boa jogatina!") },
            text = {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CoverImage(game = drawn, size = 96.dp)
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = drawn.title,
                        style = MaterialTheme.typography.titleLarge,
                        textAlign = TextAlign.Center
                    )
                    Text(drawn.genre, style = MaterialTheme.typography.bodyMedium)
                    Spacer(Modifier.height(4.dp))
                    StarsRow(rating = drawn.rating)
                }
            },
            confirmButton = {
                TextButton(onClick = { viewModel.clearDrawnGame() }) { Text("Ok") }
            }
        )
    }

    // Confirmação de exclusão
    val toDelete = gameToDelete
    if (toDelete != null) {
        AlertDialog(
            onDismissRequest = { gameToDelete = null },
            title = { Text("Excluir jogo") },
            text = { Text("Deseja remover \"${toDelete.title}\" da sua lista?") },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.deleteGame(toDelete)
                    gameToDelete = null
                }) { Text("Excluir") }
            },
            dismissButton = {
                TextButton(onClick = { gameToDelete = null }) { Text("Cancelar") }
            }
        )
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.primary
    )
}

@Composable
private fun EmptyState() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("🎮", fontSize = 56.sp)
        Spacer(Modifier.height(16.dp))
        Text(
            text = "Sua lista está vazia",
            style = MaterialTheme.typography.titleLarge
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = "Toque em \"Novo jogo\" para cadastrar seu primeiro jogo com capa, gênero e nota de 1 a 5 estrelas.",
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun GameCard(game: Game, onDelete: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CoverImage(game = game, size = 56.dp)
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = game.title,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(game.genre, style = MaterialTheme.typography.bodySmall)
                StarsRow(rating = game.rating)
                val last = game.lastPlayedAt
                if (last != null) {
                    Text(
                        text = "Jogado " + DateUtils.getRelativeTimeSpanString(last).toString().lowercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
            IconButton(onClick = onDelete) {
                Icon(Icons.Filled.Delete, contentDescription = "Excluir ${game.title}")
            }
        }
    }
}

@Composable
fun CoverImage(game: Game, size: Dp) {
    Box(
        modifier = Modifier
            .size(size)
            .clip(RoundedCornerShape(8.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant),
        contentAlignment = Alignment.Center
    ) {
        if (game.coverUri != null) {
            AsyncImage(
                model = game.coverUri,
                contentDescription = "Capa de ${game.title}",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        } else {
            Text("🎮", fontSize = (size.value / 2.5f).sp)
        }
    }
}

@Composable
fun StarsRow(rating: Int) {
    val clamped = rating.coerceIn(0, 5)
    Text(
        text = "★".repeat(clamped) + "☆".repeat(5 - clamped),
        fontSize = 16.sp,
        color = Color(0xFFFFB300)
    )
}