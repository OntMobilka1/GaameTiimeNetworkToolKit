package com.example.network.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Дто для модели данных супабейс
 *
 * Дата: 22.12.2026
 *
 * Автор: Участник 1
 */

@Serializable
data class GameDto(
    @SerialName("id")
    val id: String?,
    @SerialName("created_at")
    val createdAt: String?,
    @SerialName("name")
    val name: String,
    @SerialName("category")
    // waiting playing finished
    val category: String,
    @SerialName("win_price")
    val winPrice: String,
    @SerialName("date_from")
    val dateFrom: String,
    @SerialName("date_to")
    val dateTo: String,
    @SerialName("description")
    val description: String,
    @SerialName("creator_id")
    val creatorId: String,
    @SerialName("guest_id")
    val guestId: String?,
    @SerialName("creator_ms")
    val creatorMs: String?,
    @SerialName("guest_ms")
    val guestMs: String?,
    @SerialName("status")
    val status: String,
    @SerialName("image_url")
    val imageUrl: String?,
    @SerialName("winner_id")
    val winnerId: String?
)
