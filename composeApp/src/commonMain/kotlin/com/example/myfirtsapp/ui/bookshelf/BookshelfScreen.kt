package com.example.myfirtsapp.ui.bookshelf

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowDropDown
import androidx.compose.material.icons.rounded.CloudDownload
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.ViewAgenda
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.myfirtsapp.localization.AppStrings
import com.example.myfirtsapp.model.Book
import com.example.myfirtsapp.model.BookshelfViewMode
import com.example.myfirtsapp.model.DownloadType
import com.example.myfirtsapp.ui.components.BookCover

@Composable
fun BookshelfScreen(
    strings: AppStrings,
    books: List<Book>,
    viewMode: BookshelfViewMode,
    onViewModeSelected: (BookshelfViewMode) -> Unit,
    onDownload: (Book, DownloadType) -> Unit,
    modifier: Modifier = Modifier,
) {
    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val gridCellWidth = when {
            maxWidth < 720.dp -> 190.dp
            maxWidth < 1080.dp -> 220.dp
            else -> 250.dp
        }

        Column(modifier = Modifier.fillMaxSize()) {
            BookshelfHeader(
                strings = strings,
                booksCount = books.size,
                selectedViewMode = viewMode,
                onViewModeSelected = onViewModeSelected,
            )
            if (viewMode == BookshelfViewMode.GRID) {
                LazyVerticalGrid(
                    columns = GridCells.Adaptive(gridCellWidth),
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(
                        start = 24.dp,
                        end = 24.dp,
                        bottom = 24.dp,
                    ),
                ) {
                    items(books, key = { it.id }) { book ->
                        BookGridCard(
                            strings = strings,
                            book = book,
                            onDownload = onDownload,
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(
                        start = 24.dp,
                        end = 24.dp,
                        bottom = 24.dp,
                    ),
                ) {
                    items(items = books, key = { it.id }) { book ->
                        BookListCard(
                            strings = strings,
                            book = book,
                            onDownload = onDownload,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun BookshelfHeader(
    strings: AppStrings,
    booksCount: Int,
    selectedViewMode: BookshelfViewMode,
    onViewModeSelected: (BookshelfViewMode) -> Unit,
) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        shape = MaterialTheme.shapes.large,
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = strings.bookshelfTitle,
                        style = MaterialTheme.typography.headlineMedium,
                    )
                    Text(
                        text = strings.bookshelfSubtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 8.dp),
                    )
                }
                Spacer(Modifier.width(16.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ViewModeButton(
                        label = strings.gridViewLabel,
                        selected = selectedViewMode == BookshelfViewMode.GRID,
                        icon = Icons.Rounded.GridView,
                        onClick = { onViewModeSelected(BookshelfViewMode.GRID) },
                    )
                    ViewModeButton(
                        label = strings.listViewLabel,
                        selected = selectedViewMode == BookshelfViewMode.LIST,
                        icon = Icons.Rounded.ViewAgenda,
                        onClick = { onViewModeSelected(BookshelfViewMode.LIST) },
                    )
                }
            }
            Surface(
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.42f),
                shape = MaterialTheme.shapes.medium,
                modifier = Modifier.padding(top = 18.dp),
            ) {
                Text(
                    text = "$booksCount ${strings.booksLabel.lowercase()}",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                )
            }
        }
    }
}

@Composable
private fun ViewModeButton(
    label: String,
    selected: Boolean,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit,
) {
    if (selected) {
        FilledTonalButton(onClick = onClick) {
            Icon(imageVector = icon, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text(label)
        }
    } else {
        OutlinedButton(onClick = onClick) {
            Icon(imageVector = icon, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text(label)
        }
    }
}

@Composable
private fun BookGridCard(
    strings: AppStrings,
    book: Book,
    onDownload: (Book, DownloadType) -> Unit,
) {
    ElevatedCard(shape = MaterialTheme.shapes.large) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
        ) {
            BookCover(
                book = book,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(0.72f),
            )
            Text(
                text = book.title,
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(top = 16.dp),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = book.author,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(top = 8.dp),
            )
            Text(
                text = book.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 10.dp),
                maxLines = 4,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(Modifier.height(18.dp))
            DownloadMenuButton(
                strings = strings,
                onActionSelected = { type -> onDownload(book, type) },
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}

@Composable
private fun BookListCard(
    strings: AppStrings,
    book: Book,
    onDownload: (Book, DownloadType) -> Unit,
) {
    ElevatedCard(shape = MaterialTheme.shapes.large) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
        ) {
            if (maxWidth < 620.dp) {
                Column {
                    BookCover(
                        book = book,
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(0.78f),
                    )
                    BookContent(
                        strings = strings,
                        book = book,
                        onDownload = onDownload,
                        modifier = Modifier.padding(top = 16.dp),
                    )
                }
            } else {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(18.dp),
                ) {
                    BookCover(
                        book = book,
                        modifier = Modifier
                            .width(180.dp)
                            .aspectRatio(0.72f)
                            .clip(MaterialTheme.shapes.large),
                    )
                    BookContent(
                        strings = strings,
                        book = book,
                        onDownload = onDownload,
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
    }
}

@Composable
private fun BookContent(
    strings: AppStrings,
    book: Book,
    onDownload: (Book, DownloadType) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
    ) {
        Text(
            text = book.title,
            style = MaterialTheme.typography.headlineSmall,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
        )
        Text(
            text = book.author,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(top = 8.dp),
        )
        Text(
            text = book.description,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 12.dp),
        )
        Spacer(Modifier.height(18.dp))
        DownloadMenuButton(
            strings = strings,
            onActionSelected = { type -> onDownload(book, type) },
        )
    }
}

@Composable
private fun DownloadMenuButton(
    strings: AppStrings,
    onActionSelected: (DownloadType) -> Unit,
    modifier: Modifier = Modifier,
) {
    var expanded by remember { mutableStateOf(false) }

    Box(modifier = modifier) {
        FilledTonalButton(
            onClick = { expanded = true },
            colors = ButtonDefaults.filledTonalButtonColors(),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Icon(
                imageVector = Icons.Rounded.CloudDownload,
                contentDescription = null,
            )
            Spacer(Modifier.width(8.dp))
            Text(strings.downloadAction)
            Spacer(Modifier.weight(1f))
            Icon(
                imageVector = Icons.Rounded.ArrowDropDown,
                contentDescription = null,
                modifier = Modifier.size(20.dp),
            )
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
        ) {
            DropdownMenuItem(
                text = { Text(strings.lightweightDownloadAction) },
                onClick = {
                    expanded = false
                    onActionSelected(DownloadType.LIGHTWEIGHT)
                },
            )
            DropdownMenuItem(
                text = { Text(strings.fullDownloadAction) },
                onClick = {
                    expanded = false
                    onActionSelected(DownloadType.FULL)
                },
            )
        }
    }
}
