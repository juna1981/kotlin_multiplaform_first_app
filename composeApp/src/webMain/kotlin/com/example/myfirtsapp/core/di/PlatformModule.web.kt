package com.example.myfirtsapp.core.di

import com.example.myfirtsapp.core.data.InMemoryPreferences
import com.example.myfirtsapp.core.data.PreferencesStorage
import org.koin.dsl.bind
import org.koin.dsl.module

actual fun platformModule() = module {
    single { InMemoryPreferences() } bind PreferencesStorage::class
}
