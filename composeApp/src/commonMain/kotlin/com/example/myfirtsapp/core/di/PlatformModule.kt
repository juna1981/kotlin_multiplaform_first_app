package com.example.myfirtsapp.core.di

import org.koin.core.module.Module

/** Módulo de inyección de dependencias específico por plataforma.
 *  Cada plataforma provee la implementación de [PreferencesStorage]. */
expect fun platformModule(): Module
