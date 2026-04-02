package com.example.myfirtsapp.core.di

import com.example.myfirtsapp.AppViewModel
import com.example.myfirtsapp.core.network.HttpClientFactory
import com.example.myfirtsapp.features.auth.data.repository.AuthRepositoryImpl
import com.example.myfirtsapp.features.auth.domain.repository.AuthRepository
import com.example.myfirtsapp.features.auth.presentation.LoginViewModel
import com.example.myfirtsapp.features.bookshelf.data.repository.FakeBookRepository
import com.example.myfirtsapp.features.bookshelf.domain.repository.BookRepository
import com.example.myfirtsapp.features.bookshelf.presentation.BookshelfViewModel
import com.example.myfirtsapp.features.stats.data.repository.StatsRepositoryImpl
import com.example.myfirtsapp.features.stats.domain.repository.StatsRepository
import com.example.myfirtsapp.features.stats.presentation.StatsViewModel
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

/** Módulo principal de Koin con todas las dependencias compartidas. */
fun appModule() = module {
    // Red
    single { HttpClientFactory.create() }

    // Repositorios
    singleOf(::FakeBookRepository) bind BookRepository::class
    singleOf(::AuthRepositoryImpl) bind AuthRepository::class
    singleOf(::StatsRepositoryImpl) bind StatsRepository::class

    // ViewModel de la app (singleton compartido entre pantallas)
    singleOf(::AppViewModel)

    // ViewModels de cada pantalla (factory → nuevo por pantalla)
    factoryOf(::LoginViewModel)
    factoryOf(::BookshelfViewModel)
    factoryOf(::StatsViewModel)
}

/** Lista de todos los módulos activos (common + plataforma). */
fun allModules() = listOf(appModule(), platformModule())
