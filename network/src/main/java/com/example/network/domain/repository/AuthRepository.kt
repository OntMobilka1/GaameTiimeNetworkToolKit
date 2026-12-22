package com.example.network.domain.repository

import com.example.network.domain.model.ProfileModel

interface AuthRepository {
    suspend fun SignInWithEmail(inputEmail: String, inputPass: String)
    suspend fun SignUpWithEmail(inputEmail: String, inputPass: String, profileModel: ProfileModel)
    suspend fun LogOut()
}