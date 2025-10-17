package dev.kmp.kountry

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    initializeKoin()
    Window(
        onCloseRequest = ::exitApplication,
        title = "Kountry",
    ) {
        App()
    }
}