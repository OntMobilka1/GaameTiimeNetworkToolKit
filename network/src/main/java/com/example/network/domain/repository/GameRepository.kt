package com.example.network.domain.repository

import com.example.network.domain.model.GameModel

/**
 * Описание репозитория игры
 *
 * Дата: 22.12.2026
 *
 * Автор: Участник 1
 */

interface GameRepository {
    suspend fun createGame(gameModel: GameModel)
    suspend fun gamesList() : List<GameModel>
    suspend fun gameInfo(gameId: Long): GameModel
    suspend fun connectGame(gameId: Long)
    suspend fun saveMs(gameId: Long, column: String, msResult: String)
    suspend fun saveResult(gameId: Long, winnerId: String)
    suspend fun fetchUserStats() : List<GameModel>
}