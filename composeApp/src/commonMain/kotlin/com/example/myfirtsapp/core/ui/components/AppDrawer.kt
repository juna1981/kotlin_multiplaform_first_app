package com.example.myfirtsapp.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.myfirtsapp.core.i18n.LocalStrings

enum class DrawerItem { Bookshelf, Stats }

@Composable
fun AppDrawer(
    currentItem: DrawerItem,
    userName: String,
    onBookshelfClick: () -> Unit,
    onStatsClick: () -> Unit,
) {
    val strings = LocalStrings.current

    ModalDrawerSheet {
        // Cabecera del drawer
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.primaryContainer)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.size(32.dp)
                )
            }
            Text(
                text = userName.ifBlank { "—" },
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }

        Spacer(Modifier.height(8.dp))

        // Opciones de navegación
        NavigationDrawerItem(
            icon = { Icon(Icons.Default.Book, contentDescription = null) },
            label = { Text(strings.navBookshelf) },
            selected = currentItem == DrawerItem.Bookshelf,
            onClick = onBookshelfClick,
            modifier = Modifier.padding(horizontal = 12.dp)
        )

        NavigationDrawerItem(
            icon = { Icon(Icons.Default.BarChart, contentDescription = null) },
            label = { Text(strings.navStats) },
            selected = currentItem == DrawerItem.Stats,
            onClick = onStatsClick,
            modifier = Modifier.padding(horizontal = 12.dp)
        )
    }
}
