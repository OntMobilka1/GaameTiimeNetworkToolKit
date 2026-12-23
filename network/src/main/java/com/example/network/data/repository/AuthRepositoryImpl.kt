package com.example.network.data.repository

import com.example.network.data.client.SupaBase
import com.example.network.data.client.SupaBase.supabase
import com.example.network.data.common.NetKitLogD
import com.example.network.data.common.NetKitLogE
import com.example.network.data.common.NetKitLogI
import com.example.network.data.mapper.toDto
import com.example.network.domain.model.ProfileModel
import com.example.network.domain.repository.AuthRepository
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email
import io.github.jan.supabase.postgrest.from

class AuthRepositoryImpl : AuthRepository {

    /**
     * Реализация репозитория авторизации
     *
     * Дата: 22.12.2026
     *
     * Автор: Участник 1
     */

    private suspend fun getUserId(): String {
        try {
            supabase.auth.awaitInitialization()
            val result = supabase.auth.currentUserOrNull()?.id
            return result ?: ""
        } catch (e: Exception) {
            throw Exception(e.message)
        }
    }

    override suspend fun SignInWithEmail(inputEmail: String, inputPass: String) {
        NetKitLogI("Trying sign in")
        try {
            val result = supabase.auth.signInWith(Email) {
                email = inputEmail
                password = inputPass
            }
            NetKitLogD("Sign in complete")
            return result
        } catch (e: Exception) {
            NetKitLogE("Error sign in")
            throw Exception(e.message)
        }
    }

    override suspend fun SignUpWithEmail(
        inputEmail: String,
        inputPass: String,
        profileModel: ProfileModel
    ) {
        NetKitLogI("Trying sign up")
        try {

            supabase.auth.signUpWith(Email) {
                email = inputEmail
                password = inputPass
            }
            val currentId = getUserId()
            val data = profileModel.toDto().copy(id = currentId)
            supabase.from("profiles")
                .insert(data)
            NetKitLogD("sign up complete")
        } catch (e: Exception) {
            NetKitLogE("error sign up")
            throw Exception(e.message)
        }
    }

    override suspend fun LogOut() {
        NetKitLogI("Trying log out")
        try {
            supabase.auth.signOut()
            NetKitLogD("Log out complete")
        } catch (e: Exception) {
            NetKitLogE("Log Out goes wrong")
            throw Exception(e.message)
        }
    }
}