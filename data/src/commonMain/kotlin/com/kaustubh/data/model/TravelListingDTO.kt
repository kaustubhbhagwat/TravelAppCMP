package com.kaustubh.data.model

data class TravelListingDTO(
    val id: String,
    val title: String,
    val description: String,
    val location: String,
    val imageUrl: String,
    val pricePerNight: Double,
    val rating: Double,
    val amenities: List<String> = emptyList(),
    val hostName: String,
    val isFavourite: Boolean
)
