package com.example.network.domain.repository

import com.example.network.domain.model.ProfileModel

/**
 * Описание репозитория профиля
 *
 * Дата: 22.12.2026
 *
 * Автор: Участник 1
 */

interface ProfileRepository {
    suspend fun updateProfile(profileModel: ProfileModel)
    suspend fun getProfileInfo(): ProfileModel
    suspend fun getSessionId()
    suspend fun getAllProfiles() : List<ProfileModel>
}