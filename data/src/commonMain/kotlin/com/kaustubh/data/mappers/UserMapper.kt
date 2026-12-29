package com.kaustubh.data.mappers

import com.kaustubh.data.model.TravelListingDTO
import com.kaustubh.data.model.UserDTO
import com.kaustubh.domain.model.TravelListing
import com.kaustubh.domain.model.UserModel

object UserMapper {

    fun toDomain(dto: UserDTO,authToken:String): UserModel {
        return UserModel(
            id = dto.id,
            firstName = dto.firstName,
            lastName = dto.lastName,
            authToken = authToken,
            email = dto.email
        )
    }

    fun toDomain(dtos: List<UserDTO>, authToken: String): List<UserModel> {
        return dtos.map { toDomain(it,authToken) }
    }
}