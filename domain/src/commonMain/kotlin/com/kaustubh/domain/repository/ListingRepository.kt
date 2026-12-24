package com.kaustubh.domain.repository

import com.kaustubh.domain.model.TravelListing
import kotlinx.coroutines.flow.Flow

interface ListingRepository {
    fun getAllListing(): Flow<List<TravelListing>>
    fun getListingById(id: String): Flow<TravelListing?>
}