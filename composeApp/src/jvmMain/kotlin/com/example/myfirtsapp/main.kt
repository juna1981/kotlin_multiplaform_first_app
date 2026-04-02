package com.example.myfirtsapp

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import coil3.ImageLoader
import coil3.SingletonImageLoader
import coil3.network.ktor3.KtorNetworkFetcherFactory
import com.example.myfirtsapp.core.di.allModules
import org.koin.core.context.startKoin

fun main() {
    // Inicializar Koin para Desktop
    startKoin {
        modules(allModules())
    }

    // Configurar Coil 3
    SingletonImageLoader.setSafe { context ->
        ImageLoader.Builder(context)
            .components { add(KtorNetworkFetcherFactory()) }
            .build()
    }

    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "Librería",
        ) {
            App()
        }
    }
}
