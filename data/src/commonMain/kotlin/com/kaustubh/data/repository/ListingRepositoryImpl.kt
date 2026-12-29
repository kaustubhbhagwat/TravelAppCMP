package com.kaustubh.data.repository

import com.kaustubh.data.datasource.DummyDataSource
import com.kaustubh.data.mappers.TravelListingMapper
import com.kaustubh.domain.model.TravelListing
import com.kaustubh.domain.repository.ListingRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map

class ListingRepositoryImpl(val dataSource: DummyDataSource) : ListingRepository {
    private val _listings = MutableStateFlow<List<TravelListing>>(emptyList())
    private val listings: StateFlow<List<TravelListing>> = _listings.asStateFlow()

    override fun getAllListing(): Flow<List<TravelListing>> {
        return dataSource.listing.map {
            val domainModels = TravelListingMapper.toDomain(it)
            _listings.value = domainModels
            listings.value
        }
    }

    override fun getListingById(id:String): Flow<TravelListing?> {
        return listings.map { list ->
            list.find { it.id == id }
        }
    }

}