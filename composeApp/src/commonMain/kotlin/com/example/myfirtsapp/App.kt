package com.example.myfirtsapp

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import cafe.adriel.voyager.navigator.Navigator
import cafe.adriel.voyager.transitions.SlideTransition
import com.example.myfirtsapp.core.i18n.EnglishStrings
import com.example.myfirtsapp.core.i18n.LocalStrings
import com.example.myfirtsapp.core.i18n.SpanishStrings
import com.example.myfirtsapp.core.ui.theme.AppTheme
import com.example.myfirtsapp.features.auth.presentation.LoginScreen
import com.example.myfirtsapp.features.bookshelf.presentation.BookshelfScreen
import org.koin.compose.koinInject

/** Clave de composición para compartir el AppViewModel entre pantallas. */
val LocalAppViewModel = staticCompositionLocalOf<AppViewModel> {
    error("AppViewModel no proporcionado en el árbol de composición")
}

@Composable
fun App() {
    val appViewModel: AppViewModel = koinInject()
    val language by appViewModel.language.collectAsState()
    val isLoggedIn by appViewModel.isLoggedIn.collectAsState()

    val strings = remember(language) {
        if (language == "en") EnglishStrings else SpanishStrings
    }

    AppTheme {
        CompositionLocalProvider(
            LocalStrings provides strings,
            LocalAppViewModel provides appViewModel,
        ) {
            when (isLoggedIn) {
                // Cargando preferencias
                null -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
                // Sin sesión → Login
                false -> Navigator(LoginScreen) { navigator ->
                    SlideTransition(navigator)
                }
                // Con sesión → Bookshelf
                true -> Navigator(BookshelfScreen()) { navigator ->
                    SlideTransition(navigator)
                }
            }
        }
    }
}
