package com.example.myfirtsapp.core.di

import com.example.myfirtsapp.core.data.DataStorePreferences
import com.example.myfirtsapp.core.data.PreferencesStorage
import org.koin.dsl.bind
import org.koin.dsl.module
import java.io.File

actual fun platformModule() = module {
    single {
        val dir = File(System.getProperty("user.home"), ".libreria")
        dir.mkdirs()
        val path = File(dir, "app_prefs.preferences_pb").absolutePath
        DataStorePreferences(path)
    } bind PreferencesStorage::class
}
