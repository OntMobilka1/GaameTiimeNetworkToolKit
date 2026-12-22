package com.example.network.domain.repository

import com.example.network.domain.model.GameModel

interface GameRepository {
    suspend fun createGame(gameModel: GameModel)
    suspend fun gamesList() : List<GameModel>
    suspend fun gameInfo(gameId: String): GameModel
    suspend fun connectGame(gameId: String)
    suspend fun saveMs(gameId: String, msResult: String)
    suspend fun saveResult(gameId: String, winnerId: String)
}