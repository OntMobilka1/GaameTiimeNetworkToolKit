package com.example.network.data.mapper

import com.example.network.data.dto.ProfileDto
import com.example.network.domain.model.ProfileModel

fun ProfileDto.toDomain() : ProfileModel {
    return ProfileModel(
        id = this.id ?: "",
        userName = this.userName,
        fullName = this.fullName,
        phoneNumber = this.phoneNumber,
        userPic = this.userPic ?: "",
    )
}

fun ProfileModel.toDto() : ProfileDto{
    return ProfileDto(
        id = this.id.ifEmpty { null },
        userName = this.userName,
        fullName = this.fullName,
        phoneNumber = this.phoneNumber,
        userPic = this.userPic.ifEmpty { null }
    )
}