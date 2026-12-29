package com.kaustubh.di

import com.kaustubh.data.di.dataModule
import com.kaustubh.domain.di.domainModule
import com.kaustubh.presentation.di.presentationModule


val appModule = listOf(presentationModule, dataModule, domainModule, platformModule())

expect fun platformModule(): org.koin.core.module.Module