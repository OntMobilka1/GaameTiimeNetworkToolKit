package com.example.network.domain.model

/**
 * Чистая модель данных игры
 *
 * Дата: 22.12.2026
 *
 * Автор: Участник 1
 */

data class GameModel(
    val id: String = "",
    val createdAt: String = "",
    val name: String,
    // waiting playing finished
    val category: String,
    val winPrice: String,
    val dateFrom: String,
    val dateTo: String,
    val description: String,
    val creatorId: String = "",
    val guestId: String = "",
    val creatorMs: String = "",
    val guestMs: String = "",
    val status: String = "",
    val imageUrl: String = "",
    val winnerId: String = ""
)
