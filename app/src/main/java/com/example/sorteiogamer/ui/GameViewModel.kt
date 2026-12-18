package com.example.sorteiogamer.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.sorteiogamer.data.Game
import com.example.sorteiogamer.data.GameDao
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class GameViewModel(private val dao: GameDao) : ViewModel() {

    val games: StateFlow<List<Game>> = dao.observeAll()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val recentGames: StateFlow<List<Game>> = dao.observeRecent()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    private val _drawnGame = MutableStateFlow<Game?>(null)
    val drawnGame: StateFlow<Game?> = _drawnGame.asStateFlow()

    private val _message = MutableStateFlow<String?>(null)
    val message: StateFlow<String?> = _message.asStateFlow()

    fun addGame(title: String, genre: String, rating: Int, coverUri: String?) {
        viewModelScope.launch {
            dao.insert(
                Game(
                    title = title.trim(),
                    genre = genre,
                    rating = rating,
                    coverUri = coverUri
                )
            )
            _message.value = "\"$title\" cadastrado com sucesso!"
        }
    }

    /** Sorteia um jogo aleatório entre TODOS os cadastrados. */
    fun drawRandomGame() {
        viewModelScope.launch {
            val all = dao.observeAll().first()
            if (all.isEmpty()) {
                _message.value = "Cadastre pelo menos um jogo para sortear."
                return@launch
            }
            val picked = all.random()
            val now = System.currentTimeMillis()
            dao.markAsPlayed(picked.id, now)
            _drawnGame.value = picked.copy(
                lastPlayedAt = now,
                timesPlayed = picked.timesPlayed + 1
            )
        }
    }

    fun deleteGame(game: Game) {
        viewModelScope.launch {
            dao.delete(game)
            _message.value = "\"${game.title}\" removido da lista."
        }
    }

    fun clearDrawnGame() { _drawnGame.value = null }

    fun clearMessage() { _message.value = null }

    companion object {
        fun factory(dao: GameDao) = viewModelFactory {
            initializer { GameViewModel(dao) }
        }
    }
}