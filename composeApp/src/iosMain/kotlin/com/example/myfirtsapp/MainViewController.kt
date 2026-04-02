package com.example.myfirtsapp

import androidx.compose.ui.window.ComposeUIViewController
import coil3.ImageLoader
import coil3.SingletonImageLoader
import coil3.network.ktor3.KtorNetworkFetcherFactory
import com.example.myfirtsapp.core.di.allModules
import org.koin.core.context.GlobalContext
import org.koin.core.context.startKoin

fun MainViewController() = ComposeUIViewController {
    // Inicializar Koin una sola vez
    if (GlobalContext.getOrNull() == null) {
        startKoin {
            modules(allModules())
        }
        // Configurar Coil 3 con Ktor
        SingletonImageLoader.setSafe { context ->
            ImageLoader.Builder(context)
                .components { add(KtorNetworkFetcherFactory()) }
                .build()
        }
    }
    App()
}
