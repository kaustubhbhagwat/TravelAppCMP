package com.kaustubh.data.datasource

import com.kaustubh.data.model.TravelListingDTO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow


class DummyDataSource {
    private val _listing = MutableStateFlow(createDummyListings())
    val listing = _listing.asStateFlow()

    fun createDummyListings(): List<TravelListingDTO> {
        return listOf(
            TravelListingDTO(
                id = "1",
                title = "Luxury Beachfront Villa",
                description = "Wake up to the sound of waves in this stunning beachfront villa. Features modern amenities and private beach access.",
                location = "Maldives",
                imageUrl = "https://images.unsplash.com/photo-1499793983690-e29da59ef1c2",
                pricePerNight = 450.00,
                rating = 4.9,
                amenities = listOf("WiFi", "Pool", "Beach Access", "Kitchen", "AC"),
                hostName = "Sarah Johnson",
                isFavourite = false
            ),
            TravelListingDTO(
                id = "2",
                title = "Cozy Mountain Cabin",
                description = "Escape to this charming cabin nestled in the Swiss Alps. Enjoy hiking trails, scenic views, and a cozy fireplace.",
                location = "Swiss Alps, Switzerland",
                imageUrl = "https://images.unsplash.com/photo-1506905925346-21bda4d32df4",
                pricePerNight = 280.00,
                rating = 4.8,
                amenities = listOf("WiFi", "Fireplace", "Heating", "Mountain View", "Parking"),
                hostName = "Hans Mueller",
                isFavourite = false
            ),
            TravelListingDTO(
                id = "3",
                title = "Modern City Loft",
                description = "Stylish loft apartment in the heart of Manhattan. Walking distance to Times Square, fine dining, and shopping.",
                location = "New York City, USA",
                imageUrl = "https://images.unsplash.com/photo-1545324418-cc1a3fa10c00",
                pricePerNight = 350.00,
                rating = 4.6,
                amenities = listOf("WiFi", "Kitchen", "Washer", "City View", "Elevator"),
                hostName = "Michael Chen",
                isFavourite = false
            ),
            TravelListingDTO(
                id = "4",
                title = "Tropical Jungle Treehouse",
                description = "Immerse yourself in nature in this unique bamboo treehouse surrounded by lush green rainforest and wildlife.",
                location = "Bali, Indonesia",
                imageUrl = "https://images.unsplash.com/photo-1520250497591-112f2f40a3f4",
                pricePerNight = 190.00,
                rating = 4.7,
                amenities = listOf("WiFi", "Breakfast Included", "Balcony", "Nature View", "Pool"),
                hostName = "Wayan Ari",
                isFavourite = false
            ),
            TravelListingDTO(
                id = "5",
                title = "Historic Tuscan Villa",
                description = "Experience authentic Italian country living in a restored 18th-century villa surrounded by vineyards and olive groves.",
                location = "Florence, Italy",
                imageUrl = "https://images.unsplash.com/photo-1533105079780-92b9be482077",
                pricePerNight = 520.00,
                rating = 4.9,
                amenities = listOf("WiFi", "Wine Tasting", "Pool", "Garden", "Kitchen", "Parking"),
                hostName = "Matteo Rossi",
                isFavourite = false
            ),
            TravelListingDTO(
                id = "6",
                title = "Sunset Cliffside Bungalow",
                description = "Breathtaking panoramic ocean views from your private cliffside terrace. Perfect for romantic getaways and sunsets.",
                location = "Santorini, Greece",
                imageUrl = "https://images.unsplash.com/photo-1570077188670-e3a8d69ac5ff",
                pricePerNight = 410.00,
                rating = 4.85,
                amenities = listOf("WiFi", "Hot Tub", "Ocean View", "Terrace", "AC"),
                hostName = "Eleni Papadopoulos",
                isFavourite = false
            ),
            TravelListingDTO(
                id = "7",
                title = "Downtown Skyline Penthouse",
                description = "Luxurious penthouse featuring floor-to-ceiling windows with panoramic views of the city skyline and top-tier amenities.",
                location = "Tokyo, Japan",
                imageUrl = "https://images.unsplash.com/photo-1503899036084-c55cdd92da26",
                pricePerNight = 600.00,
                rating = 4.95,
                amenities = listOf("WiFi", "Gym", "Concierge", "City View", "bathtub", "Kitchen"),
                hostName = "Kenji Sato",
                isFavourite = false
            ),
            TravelListingDTO(
                id = "8",
                title = "Lakeside Glass Chalet",
                description = "A stunning modern glass chalet right on the shores of crystal clear alpine lake. Ultimate peace and tranquility.",
                location = "Banff, Canada",
                imageUrl = "https://images.unsplash.com/photo-1510798831971-661eb04b3739",
                pricePerNight = 340.00,
                rating = 4.75,
                amenities = listOf("WiFi", "Lake Access", "Fireplace", "Kayaks", "Deck", "BBQ"),
                hostName = "Emily Watson",
                isFavourite = false
            )
        )
    }
}
