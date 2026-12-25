package com.kaustubh.travelapp

import androidx.compose.ui.window.ComposeUIViewController
import com.kaustubh.di.appModule
import org.koin.core.context.startKoin

fun MainViewController() = ComposeUIViewController(configure = {
    startKoin { modules(appModule) }
}) { App() }
