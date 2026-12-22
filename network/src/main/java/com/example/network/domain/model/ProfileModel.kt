package com.example.network.domain.model

data class ProfileModel(
    val id: String = "",
    val userName: String,
    val fullName: String,
    val phoneNumber: String,
    val userPic: String = "",
)
