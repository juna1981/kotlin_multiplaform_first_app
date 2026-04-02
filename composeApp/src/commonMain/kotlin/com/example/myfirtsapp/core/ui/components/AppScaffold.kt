package com.example.myfirtsapp.core.ui.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.example.myfirtsapp.LocalAppViewModel
import com.example.myfirtsapp.features.bookshelf.presentation.BookshelfScreen
import com.example.myfirtsapp.features.stats.presentation.StatsScreen
import kotlinx.coroutines.launch

/**
 * Scaffold compartido para todas las pantallas post-login.
 * Incluye TopAppBar, Navigation Drawer, SnackbarHost y las acciones comunes.
 */
@Composable
fun AppScaffold(
    title: String,
    currentDrawerItem: DrawerItem,
    extraActions: @Composable RowScope.() -> Unit = {},
    content: @Composable (PaddingValues) -> Unit,
) {
    val navigator = LocalNavigator.currentOrThrow
    val appViewModel = LocalAppViewModel.current
    val userName by appViewModel.userName.collectAsState()
    val language by appViewModel.language.collectAsState()

    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    CompositionLocalProvider(LocalSnackbarHostState provides snackbarHostState) {
        ModalNavigationDrawer(
            drawerState = drawerState,
            drawerContent = {
                AppDrawer(
                    currentItem = currentDrawerItem,
                    userName = userName,
                    onBookshelfClick = {
                        scope.launch { drawerState.close() }
                        if (currentDrawerItem != DrawerItem.Bookshelf) {
                            navigator.replaceAll(BookshelfScreen())
                        }
                    },
                    onStatsClick = {
                        scope.launch { drawerState.close() }
                        if (currentDrawerItem != DrawerItem.Stats) {
                            navigator.push(StatsScreen())
                        }
                    }
                )
            }
        ) {
            Scaffold(
                topBar = {
                    AppTopBar(
                        title = title,
                        userName = userName,
                        currentLanguage = language,
                        onMenuClick = { scope.launch { drawerState.open() } },
                        onLanguageChange = { appViewModel.setLanguage(it) },
                        onLogout = { appViewModel.logout() },
                        extraActions = extraActions
                    )
                },
                snackbarHost = { SnackbarHost(snackbarHostState) },
                content = content
            )
        }
    }
}
