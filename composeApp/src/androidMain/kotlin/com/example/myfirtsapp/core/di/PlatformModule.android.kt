package com.example.myfirtsapp.core.di

import com.example.myfirtsapp.core.data.DataStorePreferences
import com.example.myfirtsapp.core.data.PreferencesStorage
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.bind
import org.koin.dsl.module

actual fun platformModule() = module {
    single {
        val path = androidContext().filesDir.absolutePath + "/app_prefs.preferences_pb"
        DataStorePreferences(path)
    } bind PreferencesStorage::class
}
