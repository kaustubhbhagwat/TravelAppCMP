package com.kaustubh.domain.di

import com.kaustubh.domain.repository.ListingRepository
import com.kaustubh.domain.repository.UserRepository
import com.kaustubh.domain.usecase.GetAllListingUseCase
import com.kaustubh.domain.usecase.SignInUseCase
import org.koin.dsl.module

val domainModule = module {
    factory {
        GetAllListingUseCase(get<ListingRepository>())
        SignInUseCase(get<UserRepository>())
    }

}