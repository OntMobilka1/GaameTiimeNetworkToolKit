package com.example.network.data.repository

import com.example.network.data.client.SupaBase.supabase
import com.example.network.data.common.NetKitLogD
import com.example.network.data.common.NetKitLogE
import com.example.network.data.common.NetKitLogI
import com.example.network.data.dto.ProfileDto
import com.example.network.data.mapper.toDomain
import com.example.network.data.mapper.toDto
import com.example.network.domain.model.ProfileModel
import com.example.network.domain.repository.ProfileRepository
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.from

class ProfileRepositoryImpl : ProfileRepository {

    private suspend fun getUserId(): String {
        try {
            supabase.auth.awaitInitialization()
            val result = supabase.auth.currentUserOrNull()?.id
            return result ?: ""
        } catch (e: Exception) {
            throw Exception(e.message)
        }
    }

    override suspend fun updateProfile(profileModel: ProfileModel) {
        NetKitLogI("Trying update profile data")
        try {
            val data = profileModel.toDto()
            val currentId = getUserId()

            supabase.from("profiles")
                .update(data) {
                    filter {
                        eq("id", currentId)
                    }
                }
            NetKitLogD("Update profile complete")
        } catch (e: Exception) {
            NetKitLogE("Update profile data error")
            throw Exception(e.message)
        }
    }

    override suspend fun getProfileInfo(): ProfileModel {
        NetKitLogI("Trying get profile info")
        try {
            val currentId = getUserId()

            val result = supabase.from("profiles")
                .select() {
                    filter {
                        eq("id", currentId)
                    }
                }
                .decodeSingle<ProfileDto>()
            return result.toDomain()
        } catch (e: Exception) {
            NetKitLogE("Profile info not geted error")
            throw Exception(e.message)
        }
    }

}