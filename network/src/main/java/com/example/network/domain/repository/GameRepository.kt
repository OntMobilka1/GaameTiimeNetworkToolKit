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
    suspend fun gameInfo(gameId: String): GameModel
    suspend fun connectGame(gameId: String)
    suspend fun saveMs(gameId: String, column: String, msResult: String)
    suspend fun saveResult(gameId: String, winnerId: String)
    suspend fun fetchUserStats() : List<GameModel>
}