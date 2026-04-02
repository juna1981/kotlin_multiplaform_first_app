package com.example.myfirtsapp

import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.tooling.preview.Preview
import com.example.myfirtsapp.app.rememberBookshelfAppState
import com.example.myfirtsapp.localization.appStrings
import com.example.myfirtsapp.model.AppMessage
import com.example.myfirtsapp.ui.login.LoginScreen
import com.example.myfirtsapp.ui.shell.MainShell
import com.example.myfirtsapp.ui.theme.BookshelfTheme
import kotlinx.coroutines.launch

@Composable
@Preview
fun App() {
    val appState = rememberBookshelfAppState()
    val strings = remember(appState.currentLanguage) { appStrings(appState.currentLanguage) }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    fun showMessage(message: AppMessage) {
        scope.launch {
            snackbarHostState.showSnackbar(strings.formatMessage(message))
        }
    }

    BookshelfTheme {
        Scaffold(
            snackbarHost = {
                SnackbarHost(hostState = snackbarHostState)
            },
        ) { paddingValues ->
            if (appState.currentUser == null) {
                LoginScreen(
                    strings = strings,
                    onLogin = { identifier, password ->
                        showMessage(appState.login(identifier, password))
                    },
                    modifier = Modifier.padding(paddingValues),
                )
            } else {
                MainShell(
                    appState = appState,
                    strings = strings,
                    onMessage = ::showMessage,
                    modifier = Modifier.padding(paddingValues),
                )
            }
        }
    }
}
