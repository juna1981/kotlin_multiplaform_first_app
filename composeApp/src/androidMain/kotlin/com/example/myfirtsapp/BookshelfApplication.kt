package com.example.myfirtsapp

import android.app.Application
import coil3.ImageLoader
import coil3.SingletonImageLoader
import coil3.network.ktor3.KtorNetworkFetcherFactory
import com.example.myfirtsapp.core.di.allModules
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

class BookshelfApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        // Inicializar Koin con el contexto de Android
        startKoin {
            androidLogger(Level.ERROR)
            androidContext(this@BookshelfApplication)
            modules(allModules())
        }

        // Configurar Coil 3 con Ktor como motor de red
        SingletonImageLoader.setSafe { context ->
            ImageLoader.Builder(context)
                .components { add(KtorNetworkFetcherFactory()) }
                .build()
        }
    }
}
