package com.example.network.data.repository

import com.example.network.data.client.SupaBase.supabase
import com.example.network.data.common.NetKitLogD
import com.example.network.data.common.NetKitLogE
import com.example.network.data.common.NetKitLogI
import com.example.network.data.dto.GameDto
import com.example.network.data.mapper.toDomain
import com.example.network.data.mapper.toDto
import com.example.network.domain.model.GameModel
import com.example.network.domain.repository.GameRepository
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.from


/**
 * Реализация репозитория игры
 *
 * Дата: 22.12.2026
 *
 * Автор: Участник 1
 */

class GameRepositoryImpl : GameRepository {

    private suspend fun getUserId(): String {
        try {
            supabase.auth.awaitInitialization()
            val result = supabase.auth.currentUserOrNull()?.id
            return result ?: ""
        } catch (e: Exception) {
            throw Exception(e.message)
        }
    }

    override suspend fun createGame(gameModel: GameModel) {
        NetKitLogI("Starting create game")
        try {
            val currentId = getUserId()
            val data = gameModel.copy(creatorId = currentId).toDto()

            supabase.from("games")
                .insert(data)
            NetKitLogD("Game create complete")
        } catch (e: Exception) {
            NetKitLogE("Error game create")
            throw Exception(e.message)
        }
    }

    override suspend fun gamesList(): List<GameModel> {
        NetKitLogI("Trying get games list")
        try {
            val result = supabase.from("games")
                .select()
                .decodeList<GameDto>()
                .map { it.toDomain() }
            NetKitLogD("Successfully fetched ${result.size} games")
            return result
        } catch (e: Exception) {
            NetKitLogE("Error get games list")
            throw Exception(e.message)
        }
    }

    override suspend fun gameInfo(gameId: String): GameModel {
        NetKitLogI("Get game info try")
        try {
            val result = supabase.from("games")
                .select() {
                    filter {
                        eq("id", gameId)
                    }
                }
                .decodeSingle<GameDto>()
                .toDomain()
            NetKitLogD("Game info fetched")
            return result
        } catch (e: Exception) {
            NetKitLogE("Game info error")
            throw Exception(e.message)
        }
    }

    override suspend fun connectGame(gameId: String) {
        NetKitLogI("Trying connect to a game")
        try {
            val currentId = getUserId()

            supabase.from("games")
                .update(
                    {
                        set("guest_id", currentId)
                        set("status", "playing")
                    }
                ) {
                    filter {
                        eq("id", gameId)
                    }
                }
            NetKitLogD("Connected successfully")
        } catch (e: Exception) {
            NetKitLogE("Error connect to a game")
            throw Exception(e.message)
        }
    }

    override suspend fun saveMs(gameId: String, column: String, msResult: String) {
        NetKitLogI("Trying to save ms")
        try {
            supabase.from("games")
                .update(
                    {
                        set(column, msResult)
                    }
                ) {
                    filter { eq("id", gameId) }
                }
            NetKitLogD("Saving nice nice nice")
        } catch (e: Exception) {
            NetKitLogE("Error save ms")
            throw Exception(e.message)
        }
    }

    override suspend fun saveResult(gameId: String, winnerId: String) {
        NetKitLogI("Trying to save result")
        try {
            supabase.from("games")
                .update(
                    {
                        set("winner_id", winnerId)
                        set("status", "finished")
                    }
                ) {
                    filter { eq("id", gameId) }
                }
            NetKitLogD("Successfully saving result game")
        } catch (e: Exception) {
            NetKitLogE("Error save game result")
            throw Exception(e.message)
        }
    }

    override suspend fun fetchUserStats(): List<GameModel> {
        NetKitLogI("Trying to fetch user stats")
        try {
            val currentId = getUserId()

            val result = supabase.from("games")
                .select() {
                    filter {
                        or {
                            eq("creator_id", currentId)
                            eq("guest_id", currentId)
                        }
                    }
                }
                .decodeList<GameDto>()
                .map { it.toDomain() }
            NetKitLogD("Fetched user stats")
            return result
        } catch (e: Exception) {
            NetKitLogE("Error fetch user stats")
            throw Exception(e.message)
        }
    }
}