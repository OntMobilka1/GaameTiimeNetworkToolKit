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
data class ProfileDto(
    @SerialName("id")
    val id: String? = null,
    @SerialName("user_name")
    val userName: String,
    @SerialName("full_name")
    val fullName: String,
    @SerialName("phone_number")
    val phoneNumber: String,
    @SerialName("user_pic")
    val userPic: String? = null
)
