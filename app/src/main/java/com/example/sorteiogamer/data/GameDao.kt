package com.example.sorteiogamer.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface GameDao {

    // Todos os jogos: primeiro os já sorteados (mais recentes), depois os nunca jogados
    @Query(
        "SELECT * FROM games ORDER BY " +
                "CASE WHEN lastPlayedAt IS NULL THEN 1 ELSE 0 END, " +
                "lastPlayedAt DESC, title COLLATE NOCASE ASC"
    )
    fun observeAll(): Flow<List<Game>>

    // Histórico: últimos 5 jogos sorteados
    @Query("SELECT * FROM games WHERE lastPlayedAt IS NOT NULL ORDER BY lastPlayedAt DESC LIMIT 5")
    fun observeRecent(): Flow<List<Game>>

    @Insert
    suspend fun insert(game: Game): Long

    @Query("UPDATE games SET lastPlayedAt = :timestamp, timesPlayed = timesPlayed + 1 WHERE id = :id")
    suspend fun markAsPlayed(id: Long, timestamp: Long)

    @Delete
    suspend fun delete(game: Game)
}