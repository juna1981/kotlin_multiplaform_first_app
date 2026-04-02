package com.example.myfirtsapp.features.bookshelf.presentation.components

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Download
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myfirtsapp.core.i18n.LocalStrings
import com.example.myfirtsapp.features.bookshelf.domain.model.Book
import com.example.myfirtsapp.features.bookshelf.domain.model.DownloadType

/** Botón de descarga compartido entre lista y cuadrícula. */
@Composable
fun DownloadButton(
    book: Book,
    isDownloading: Boolean,
    onDownload: (DownloadType) -> Unit,
) {
    val strings = LocalStrings.current
    var showMenu by remember { mutableStateOf(false) }

    FilledTonalIconButton(
        onClick = { showMenu = true },
        modifier = Modifier.size(36.dp),
        enabled = !isDownloading
    ) {
        if (isDownloading) {
            CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
        } else {
            Icon(
                Icons.Default.Download,
                contentDescription = strings.bookshelfDownload,
                modifier = Modifier.size(20.dp)
            )
        }
    }

    DropdownMenu(
        expanded = showMenu,
        onDismissRequest = { showMenu = false }
    ) {
        DropdownMenuItem(
            text = {
                Text("📄 ${strings.bookshelfDownloadLight}  —  ${"%.1f".format(book.fileSizeLightMb)} ${strings.mbUnit}")
            },
            onClick = {
                showMenu = false
                onDownload(DownloadType.LIGHT)
            }
        )
        DropdownMenuItem(
            text = {
                Text("📕 ${strings.bookshelfDownloadFull}  —  ${"%.1f".format(book.fileSizeFullMb)} ${strings.mbUnit}")
            },
            onClick = {
                showMenu = false
                onDownload(DownloadType.FULL)
            }
        )
    }
}
