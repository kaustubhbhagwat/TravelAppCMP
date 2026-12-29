package com.kaustubh.presentation.di

import com.kaustubh.domain.model.TravelListing
import com.kaustubh.domain.usecase.GetAllListingUseCase
import com.kaustubh.domain.usecase.SignInUseCase
import com.kaustubh.presentation.feature.listings.TravelListingViewModel
import com.kaustubh.presentation.feature.signin.SignInViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module


val presentationModule = module {
    viewModel { TravelListingViewModel(get<GetAllListingUseCase>()) }
    viewModel { SignInViewModel(get<SignInUseCase>()) }

}