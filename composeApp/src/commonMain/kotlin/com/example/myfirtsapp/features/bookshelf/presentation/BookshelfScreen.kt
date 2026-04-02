package com.example.myfirtsapp.features.bookshelf.presentation

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.ViewList
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.koin.koinScreenModel
import com.example.myfirtsapp.core.i18n.LocalStrings
import com.example.myfirtsapp.core.ui.components.AppScaffold
import com.example.myfirtsapp.core.ui.components.DrawerItem
import com.example.myfirtsapp.core.ui.components.LocalSnackbarHostState
import com.example.myfirtsapp.features.bookshelf.presentation.components.BookGridItem
import com.example.myfirtsapp.features.bookshelf.presentation.components.BookListItem

data object BookshelfScreen : Screen {
    @Composable
    override fun Content() {
        val viewModel: BookshelfViewModel = koinScreenModel()
        val strings = LocalStrings.current

        val uiState by viewModel.uiState.collectAsState()
        val isGridView by viewModel.isGridView.collectAsState()
        val downloadState by viewModel.downloadState.collectAsState()
        val snackbar = LocalSnackbarHostState.current

        // Mostrar snackbar al completar descarga
        LaunchedEffect(downloadState) {
            if (downloadState is DownloadState.Done) {
                snackbar.showSnackbar((downloadState as DownloadState.Done).message)
            }
        }

        AppScaffold(
            title = strings.bookshelfTitle,
            currentDrawerItem = DrawerItem.Bookshelf,
            extraActions = {
                IconButton(onClick = viewModel::toggleViewMode) {
                    Icon(
                        imageVector = if (isGridView) Icons.Default.ViewList else Icons.Default.GridView,
                        contentDescription = if (isGridView) strings.toolbarViewList else strings.toolbarViewGrid
                    )
                }
            }
        ) { padding ->
            when (val state = uiState) {
                is BookshelfUiState.Loading -> {
                    Box(
                        modifier = Modifier.fillMaxSize().padding(padding),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                is BookshelfUiState.Error -> {
                    Box(
                        modifier = Modifier.fillMaxSize().padding(padding),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(state.message, color = MaterialTheme.colorScheme.error)
                    }
                }

                is BookshelfUiState.Success -> {
                    AnimatedContent(
                        targetState = isGridView,
                        transitionSpec = { fadeIn() togetherWith fadeOut() },
                        label = "ViewModeTransition"
                    ) { gridMode ->
                        if (gridMode) {
                            LazyVerticalGrid(
                                columns = GridCells.Fixed(2),
                                contentPadding = PaddingValues(
                                    top = padding.calculateTopPadding() + 12.dp,
                                    bottom = padding.calculateBottomPadding() + 12.dp,
                                    start = 12.dp,
                                    end = 12.dp
                                ),
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp),
                                modifier = Modifier.fillMaxSize()
                            ) {
                                items(state.books, key = { it.id }) { book ->
                                    BookGridItem(
                                        book = book,
                                        isDownloading = downloadState is DownloadState.Downloading &&
                                                (downloadState as DownloadState.Downloading).bookId == book.id,
                                        onDownload = { type -> viewModel.download(book, type) }
                                    )
                                }
                            }
                        } else {
                            LazyColumn(
                                contentPadding = PaddingValues(
                                    top = padding.calculateTopPadding() + 12.dp,
                                    bottom = padding.calculateBottomPadding() + 12.dp,
                                    start = 12.dp,
                                    end = 12.dp
                                ),
                                verticalArrangement = Arrangement.spacedBy(12.dp),
                                modifier = Modifier.fillMaxSize()
                            ) {
                                items(state.books, key = { it.id }) { book ->
                                    BookListItem(
                                        book = book,
                                        isDownloading = downloadState is DownloadState.Downloading &&
                                                (downloadState as DownloadState.Downloading).bookId == book.id,
                                        onDownload = { type -> viewModel.download(book, type) }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
