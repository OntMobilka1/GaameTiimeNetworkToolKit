package com.example.network.data.mapper

import com.example.network.data.dto.GameDto
import com.example.network.domain.model.GameModel

/**
 * Мапперы для модели игры Data-Domain
 *
 * Дата: 22.12.2026
 *
 * Автор: Участник 1
 */

fun GameDto.toDomain() : GameModel {
    return GameModel(
        id = this.id ?: "",
        createdAt = this.createdAt ?: "",
        name = this.name,
        category = this.category,
        winPrice = this.winPrice,
        dateFrom = this.dateFrom,
        dateTo = this.dateTo,
        description = this.description,
        creatorId = this.creatorId,
        guestId = this.guestId ?: "",
        creatorMs = this.creatorMs ?: "",
        guestMs = this.guestMs?: "",
        status = this.status,
        imageUrl = this.imageUrl ?: "",
        winnerId = this.winnerId ?: ""
    )
}

fun GameModel.toDto() : GameDto {
    return GameDto(
        id = this.id.ifEmpty { null },
        createdAt = this.createdAt.ifEmpty { null },
        name = this.name,
        category = this.category,
        winPrice = this.winPrice,
        dateFrom = this.dateFrom,
        dateTo = this.dateTo,
        description = this.description,
        creatorId = this.creatorId,
        guestId = this.guestId.ifEmpty { null },
        creatorMs = this.creatorMs.ifEmpty { null },
        guestMs = this.guestMs.ifEmpty { null },
        status = this.status,
        imageUrl = this.imageUrl.ifEmpty { null },
        winnerId = this.winnerId.ifEmpty { null }
    )
}