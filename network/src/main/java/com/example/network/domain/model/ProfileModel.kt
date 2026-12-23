package com.example.network.domain.model

/**
 * Чистая модель данных профиля
 *
 * Дата: 22.12.2026
 *
 * Автор: Участник 1
 */


data class ProfileModel(
    val id: String = "",
    val userName: String,
    val fullName: String,
    val phoneNumber: String,
    val userPic: String = "",
)
