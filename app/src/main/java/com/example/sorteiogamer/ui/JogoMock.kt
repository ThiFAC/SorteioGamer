package com.example.sorteiogamer.ui

data class JogoMock(
    val id: Long,
    val nome: String,
    val plataforma: String,
    val genero: String,
    val jogado: Boolean = false,
    val capaUri: String? = null
)

val jogosExemplo = listOf(
    JogoMock(1, "Hollow Knight", "PC", "Metroidvania", capaUri = "android.resource://com.example.sorteiogamer/drawable/hollow_knight"),
    JogoMock(2, "Hades", "PC", "Roguelike", capaUri = "android.resource://com.example.sorteiogamer/drawable/hades_capa"),
    JogoMock(3, "Celeste", "Nintendo Switch", "Plataforma", capaUri = "android.resource://com.example.sorteiogamer/drawable/celeste_capa"),
    JogoMock(4, "God of War", "PlayStation", "Ação", jogado = true, capaUri = "android.resource://com.example.sorteiogamer/drawable/gow_capa")
)