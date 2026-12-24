package com.kaustubh.data.mappers

import com.kaustubh.data.model.TravelListingDTO
import com.kaustubh.domain.model.TravelListing

object TravelListingMapper {

    fun toDomain(dto: TravelListingDTO) : TravelListing {
        return TravelListing(
            id = dto.id,
            title = dto.title,
            description = dto.description,
            location = dto.location,
            imageUrl = dto.imageUrl,
            pricePerNight = dto.pricePerNight,
            rating = dto.rating,
            amenities = dto.amenities ?: emptyList(),
            hostName = dto.hostName,
            isFavourite = dto.isFavourite
        )
    }

    fun toDomain(dtos: List<TravelListingDTO>) : List<TravelListing>{
        return dtos.map { toDomain(it) }
    }

    fun toDto(domain: TravelListing): TravelListingDTO{
        return TravelListingDTO(
            id = domain.id,
            title = domain.title,
            description = domain.description,
            location = domain.location,
            imageUrl = domain.imageUrl,
            pricePerNight = domain.pricePerNight,
            rating = domain.rating,
            amenities = domain.amenities ?: emptyList(),
            hostName = domain.hostName,
            isFavourite = domain.isFavourite
        )
    }
}