package com.kaustubh.domain.usecase

import com.kaustubh.domain.model.TravelListing
import com.kaustubh.domain.repository.ListingRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GetAllListingUseCase(private val repository: ListingRepository) {
    fun execute(): Flow<List<TravelListing>>{
        val data = repository.getAllListing()
        data.map {
            it.sortedByDescending { listing ->
                listing.rating
            }
        }
        return data
    }
}