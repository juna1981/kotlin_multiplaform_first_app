package com.example.myfirtsapp.core.ui.components

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import com.example.myfirtsapp.core.i18n.LocalStrings

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar(
    title: String,
    userName: String,
    currentLanguage: String,
    onMenuClick: () -> Unit,
    onLanguageChange: (String) -> Unit,
    onLogout: () -> Unit,
    extraActions: @Composable RowScope.() -> Unit = {},
) {
    val strings = LocalStrings.current
    var showLanguageMenu by remember { mutableStateOf(false) }
    var showProfileMenu by remember { mutableStateOf(false) }

    TopAppBar(
        title = { Text(title) },
        navigationIcon = {
            IconButton(onClick = onMenuClick) {
                Icon(Icons.Default.Menu, contentDescription = strings.navBookshelf)
            }
        },
        actions = {
            // Acciones extra (ej. toggle de vista en Bookshelf)
            extraActions()

            // Selector de idioma
            IconButton(onClick = { showLanguageMenu = true }) {
                Icon(Icons.Default.Language, contentDescription = strings.toolbarLanguage)
            }
            DropdownMenu(
                expanded = showLanguageMenu,
                onDismissRequest = { showLanguageMenu = false }
            ) {
                DropdownMenuItem(
                    text = { Text(strings.languageSpanish) },
                    onClick = {
                        onLanguageChange("es")
                        showLanguageMenu = false
                    },
                    trailingIcon = if (currentLanguage == "es") ({
                        Text("✓", color = MaterialTheme.colorScheme.primary)
                    }) else null
                )
                DropdownMenuItem(
                    text = { Text(strings.languageEnglish) },
                    onClick = {
                        onLanguageChange("en")
                        showLanguageMenu = false
                    },
                    trailingIcon = if (currentLanguage == "en") ({
                        Text("✓", color = MaterialTheme.colorScheme.primary)
                    }) else null
                )
            }

            // Perfil
            IconButton(onClick = { showProfileMenu = true }) {
                Icon(Icons.Default.Person, contentDescription = strings.toolbarProfile)
            }
            DropdownMenu(
                expanded = showProfileMenu,
                onDismissRequest = { showProfileMenu = false }
            ) {
                DropdownMenuItem(
                    text = {
                        Text(
                            text = userName,
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                    },
                    onClick = {},
                    enabled = false
                )
                HorizontalDivider()
                DropdownMenuItem(
                    text = { Text(strings.toolbarLogout) },
                    onClick = {
                        showProfileMenu = false
                        onLogout()
                    }
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
            navigationIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
            actionIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
        )
    )
}
