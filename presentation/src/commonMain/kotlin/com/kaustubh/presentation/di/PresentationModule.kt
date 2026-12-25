package com.kaustubh.presentation.di

import com.kaustubh.presentation.listings.TravelListingViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module


val presentationModule = module {
    viewModel { TravelListingViewModel(get()) }
}