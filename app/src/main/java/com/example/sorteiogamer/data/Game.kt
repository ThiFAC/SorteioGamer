package com.example.sorteiogamer.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "games")
data class Game(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val title: String,
    val genre: String,
    val rating: Int,                 // 1 a 5
    val coverUri: String? = null,    // URI da imagem escolhida na galeria
    val lastPlayedAt: Long? = null,  // data do último sorteio
    val timesPlayed: Int = 0         // quantas vezes foi sorteado
)

val GAME_GENRES = listOf(
    "Ação",
    "Aventura",
    "RPG",
    "Estratégia",
    "Esporte",
    "Corrida",
    "Puzzle",
    "Terror",
    "Simulação",
    "Família",
    "Outro"
)