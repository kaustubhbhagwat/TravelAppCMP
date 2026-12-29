package com.kaustubh.data.di

import com.kaustubh.data.datasource.DummyDataSource
import com.kaustubh.data.repository.ListingRepositoryImpl
import com.kaustubh.domain.repository.ListingRepository
import org.koin.dsl.module

val dataModule = module {
    single { DummyDataSource() }

    single<ListingRepository> {
        ListingRepositoryImpl(get())
    }
}