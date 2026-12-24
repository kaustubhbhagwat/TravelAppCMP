package com.kaustubh.presentation.listings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kaustubh.domain.usecase.GetAllListingUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TraveListingViewModel(val getAllListingUseCase: GetAllListingUseCase) : ViewModel() {

    private val _uiState = MutableStateFlow(TraveListingUiState())
    val uiState = _uiState.asStateFlow()

    init {

        loadTravelListings()
    }

    private fun loadTravelListings() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null, listings = emptyList())
        }
    }
}