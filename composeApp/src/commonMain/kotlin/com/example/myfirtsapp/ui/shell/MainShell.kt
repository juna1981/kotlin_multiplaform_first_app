package com.example.myfirtsapp.ui.shell

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.LibraryBooks
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.rounded.Insights
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.VerticalDivider
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.myfirtsapp.app.BookshelfAppState
import com.example.myfirtsapp.localization.AppStrings
import com.example.myfirtsapp.model.AppLanguage
import com.example.myfirtsapp.model.AppMessage
import com.example.myfirtsapp.model.AppSection
import com.example.myfirtsapp.ui.bookshelf.BookshelfScreen
import com.example.myfirtsapp.ui.statistics.StatisticsScreen
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainShell(
    appState: BookshelfAppState,
    strings: AppStrings,
    onMessage: (AppMessage) -> Unit,
    modifier: Modifier = Modifier,
) {
    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.background,
                        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                    ),
                ),
            )
    ) {
        val compactNavigation = maxWidth < 960.dp
        val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
        val scope = rememberCoroutineScope()

        val shellContent: @Composable () -> Unit = {
            Scaffold(
                containerColor = androidx.compose.ui.graphics.Color.Transparent,
                topBar = {
                    TopAppBar(
                        title = {
                            Column {
                                Text(
                                    text = strings.sectionTitle(appState.currentSection),
                                    style = MaterialTheme.typography.titleLarge.copy(
                                        fontFamily = FontFamily.Serif,
                                        fontWeight = FontWeight.Bold,
                                    ),
                                )
                                Text(
                                    text = strings.appTitle,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        },
                        navigationIcon = {
                            if (compactNavigation) {
                                IconButton(
                                    onClick = {
                                        scope.launch { drawerState.open() }
                                    },
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Menu,
                                        contentDescription = strings.openNavigationMenu,
                                    )
                                }
                            }
                        },
                        actions = {
                            LanguageMenu(
                                strings = strings,
                                currentLanguage = appState.currentLanguage,
                                onLanguageSelected = appState::selectLanguage,
                            )
                            ProfileMenu(
                                strings = strings,
                                currentUser = appState.currentUser?.identifier.orEmpty(),
                                onLogout = {
                                    appState.logout()?.let(onMessage)
                                },
                            )
                            Spacer(Modifier.width(8.dp))
                        },
                    )
                },
            ) { innerPadding ->
                if (compactNavigation) {
                    MainContent(
                        appState = appState,
                        strings = strings,
                        onMessage = onMessage,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                    )
                } else {
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                    ) {
                        PermanentNavigation(
                            strings = strings,
                            activeSection = appState.currentSection,
                            activeUser = appState.currentUser?.identifier,
                            onSectionSelected = appState::selectSection,
                            modifier = Modifier
                                .width(296.dp)
                                .fillMaxHeight(),
                        )
                        VerticalDivider()
                        MainContent(
                            appState = appState,
                            strings = strings,
                            onMessage = onMessage,
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }
        }

        if (compactNavigation) {
            ModalNavigationDrawer(
                drawerState = drawerState,
                drawerContent = {
                    ModalDrawerSheet(drawerShape = RoundedCornerShape(topEnd = 28.dp, bottomEnd = 28.dp)) {
                        PermanentNavigation(
                            strings = strings,
                            activeSection = appState.currentSection,
                            activeUser = appState.currentUser?.identifier,
                            onSectionSelected = { section ->
                                appState.selectSection(section)
                                scope.launch { drawerState.close() }
                            },
                            modifier = Modifier.width(320.dp),
                        )
                    }
                },
                content = shellContent,
            )
        } else {
            shellContent()
        }
    }
}

@Composable
private fun MainContent(
    appState: BookshelfAppState,
    strings: AppStrings,
    onMessage: (AppMessage) -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier.fillMaxSize()) {
        when (appState.currentSection) {
            AppSection.BOOKSHELF -> BookshelfScreen(
                strings = strings,
                books = appState.books,
                viewMode = appState.bookshelfViewMode,
                onViewModeSelected = appState::setViewMode,
                onDownload = { book, type ->
                    onMessage(appState.requestDownload(book, type))
                },
                modifier = Modifier.fillMaxSize(),
            )

            AppSection.STATISTICS -> StatisticsScreen(
                strings = strings,
                statistics = appState.statistics,
                modifier = Modifier.fillMaxSize(),
            )
        }
    }
}

@Composable
private fun PermanentNavigation(
    strings: AppStrings,
    activeSection: AppSection,
    activeUser: String?,
    onSectionSelected: (AppSection) -> Unit,
    modifier: Modifier = Modifier,
) {
    val navigationItems = remember(strings) {
        listOf(
            NavigationDestination(
                section = AppSection.BOOKSHELF,
                label = strings.booksLabel,
                icon = Icons.AutoMirrored.Rounded.LibraryBooks,
            ),
            NavigationDestination(
                section = AppSection.STATISTICS,
                label = strings.statsLabel,
                icon = Icons.Rounded.Insights,
            ),
        )
    }

    Column(
        modifier = modifier
            .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.82f))
            .padding(horizontal = 20.dp, vertical = 24.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.size(54.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.LibraryBooks,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                    )
                }
            }
            Column(modifier = Modifier.padding(start = 14.dp)) {
                Text(
                    text = strings.appTitle,
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                    ),
                )
                Text(
                    text = strings.navigationLabel,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp),
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = strings.activeUserMetric,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.secondary,
                )
                Text(
                    text = strings.activeUserLabel(activeUser),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(top = 6.dp),
                )
            }
        }

        Spacer(Modifier.height(24.dp))
        navigationItems.forEach { item ->
            NavigationDrawerItem(
                label = { Text(item.label) },
                selected = item.section == activeSection,
                onClick = { onSectionSelected(item.section) },
                icon = {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = null,
                    )
                },
                shape = RoundedCornerShape(20.dp),
                colors = NavigationDrawerItemDefaults.colors(
                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                ),
                modifier = Modifier.padding(bottom = 8.dp),
            )
        }
    }
}

@Composable
private fun LanguageMenu(
    strings: AppStrings,
    currentLanguage: AppLanguage,
    onLanguageSelected: (AppLanguage) -> Unit,
) {
    var expanded by remember { mutableStateOf(false) }

    Box {
        IconButton(onClick = { expanded = true }) {
            Icon(
                imageVector = Icons.Rounded.Language,
                contentDescription = strings.openLanguageMenu,
            )
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
        ) {
            listOf(AppLanguage.ENGLISH, AppLanguage.SPANISH).forEach { language ->
                DropdownMenuItem(
                    text = { Text(strings.languageName(language)) },
                    onClick = {
                        onLanguageSelected(language)
                        expanded = false
                    },
                    leadingIcon = {
                        if (language == currentLanguage) {
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(10.dp),
                            ) {}
                        } else {
                            Spacer(Modifier.size(10.dp))
                        }
                    },
                )
            }
        }
    }
}

@Composable
private fun ProfileMenu(
    strings: AppStrings,
    currentUser: String,
    onLogout: () -> Unit,
) {
    var expanded by remember { mutableStateOf(false) }

    Box {
        IconButton(onClick = { expanded = true }) {
            Icon(
                imageVector = Icons.Rounded.Person,
                contentDescription = strings.openProfileMenu,
            )
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
        ) {
            DropdownMenuItem(
                text = {
                    Column {
                        Text(
                            text = strings.profileLabel,
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                        )
                        Text(
                            text = currentUser,
                            style = MaterialTheme.typography.bodyMedium,
                        )
                    }
                },
                enabled = false,
                onClick = {},
            )
            HorizontalDivider()
            DropdownMenuItem(
                text = { Text(strings.logoutAction) },
                onClick = {
                    expanded = false
                    onLogout()
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.Logout,
                        contentDescription = null,
                    )
                },
            )
        }
    }
}

private data class NavigationDestination(
    val section: AppSection,
    val label: String,
    val icon: ImageVector,
)
