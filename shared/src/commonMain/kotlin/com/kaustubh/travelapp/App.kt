package com.kaustubh.travelapp


import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kaustubh.data.DummyDataSource
import com.kaustubh.data.repository.ListingRepositoryImpl
import com.kaustubh.domain.usecase.GetAllListingUseCase
import com.kaustubh.listings.TravelListingScreen
import com.kaustubh.presentation.listings.TravelListingViewModel
import com.kaustubh.ui.LoginScreen

@Composable
@Preview
fun App() {
    MaterialTheme {
        LoginScreen()
    }
}
