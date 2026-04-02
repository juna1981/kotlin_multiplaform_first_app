package com.example.myfirtsapp.core.di

import com.example.myfirtsapp.core.data.DataStorePreferences
import com.example.myfirtsapp.core.data.PreferencesStorage
import org.koin.dsl.bind
import org.koin.dsl.module
import platform.Foundation.NSHomeDirectory

actual fun platformModule() = module {
    single {
        val path = NSHomeDirectory() + "/Documents/app_prefs.preferences_pb"
        DataStorePreferences(path)
    } bind PreferencesStorage::class
}
