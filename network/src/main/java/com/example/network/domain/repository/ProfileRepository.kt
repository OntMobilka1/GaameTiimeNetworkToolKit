package com.example.network.domain.repository

import com.example.network.domain.model.ProfileModel

interface ProfileRepository {
    suspend fun updateProfile(profileModel: ProfileModel)
    suspend fun getProfileInfo(): ProfileModel
}