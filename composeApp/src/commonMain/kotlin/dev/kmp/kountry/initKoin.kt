package dev.kmp.kountry

import dev.faizal.shared.di.appModule
import org.koin.core.context.startKoin

fun initializeKoin(){
    startKoin {
        modules(appModule)
    }
}