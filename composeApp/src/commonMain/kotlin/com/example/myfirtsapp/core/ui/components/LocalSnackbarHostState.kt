package com.example.myfirtsapp.core.ui.components

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.compositionLocalOf

/** Permite acceder al SnackbarHostState desde cualquier composable hijo. */
val LocalSnackbarHostState = compositionLocalOf<SnackbarHostState> {
    error("SnackbarHostState no proporcionado")
}
