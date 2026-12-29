package com.kaustubh.presentation.feature.listings

import com.kaustubh.domain.model.TravelListing

data class TraveListingUiState(
    val listings: List<TravelListing> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
) {
    val hasListings: Boolean
        get() = listings.isNotEmpty()

    val showEmptyState: Boolean
        get() = !isLoading && !hasListings && errorMessage == null
}