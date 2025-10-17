package dev.kmp.kountry

import androidx.compose.ui.window.ComposeUIViewController

fun MainViewController() = ComposeUIViewController(
    configure = { initializeKoin()  }
) { App() }