package com.example.myfirtsapp.localization

import com.example.myfirtsapp.model.AppLanguage
import com.example.myfirtsapp.model.AppMessage
import com.example.myfirtsapp.model.AppSection
import com.example.myfirtsapp.model.DownloadType

sealed interface AppStrings {
    val appTitle: String
    val loginEyebrow: String
    val loginTitle: String
    val loginSubtitle: String
    val identifierLabel: String
    val passwordLabel: String
    val loginAction: String
    val bookshelfTitle: String
    val bookshelfSubtitle: String
    val statisticsTitle: String
    val statisticsSubtitle: String
    val navigationLabel: String
    val profileLabel: String
    val languageLabel: String
    val logoutAction: String
    val booksLabel: String
    val statsLabel: String
    val gridViewLabel: String
    val listViewLabel: String
    val downloadAction: String
    val lightweightDownloadAction: String
    val fullDownloadAction: String
    val activeUserMetric: String
    val currentLanguageMetric: String
    val loginCountMetric: String
    val totalDownloadsMetric: String
    val lightweightDownloadsMetric: String
    val fullDownloadsMetric: String
    val lastDownloadedBookMetric: String
    val simulatedErrorsMetric: String
    val lastErrorMetric: String
    val downloadsByBookTitle: String
    val noDownloadsYet: String
    val noErrorsYet: String
    val noActiveUser: String
    val shelfOverviewLabel: String
    val libraryCollectionLabel: String
    val accountPreviewLabel: String
    val openNavigationMenu: String
    val openLanguageMenu: String
    val openProfileMenu: String
    val showPassword: String
    val hidePassword: String

    fun sectionTitle(section: AppSection): String

    fun languageName(language: AppLanguage): String

    fun downloadTypeLabel(type: DownloadType): String

    fun formatMessage(message: AppMessage): String

    fun downloadCountLabel(count: Int): String

    fun lastDownloadedBookLabel(bookTitle: String?): String

    fun lastErrorLabel(message: String?): String

    fun activeUserLabel(user: String?): String
}

fun appStrings(language: AppLanguage): AppStrings = when (language) {
    AppLanguage.ENGLISH -> EnglishStrings
    AppLanguage.SPANISH -> SpanishStrings
}

private data object EnglishStrings : AppStrings {
    override val appTitle = "Shelfspace"
    override val loginEyebrow = "Digital bookshelf"
    override val loginTitle = "Welcome back"
    override val loginSubtitle = "Use a mock account to enter the shared library workspace."
    override val identifierLabel = "Name or email"
    override val passwordLabel = "Password"
    override val loginAction = "Log in"
    override val bookshelfTitle = "Bookshelf"
    override val bookshelfSubtitle = "Browse mock titles, switch layouts, and trigger download actions."
    override val statisticsTitle = "Statistics"
    override val statisticsSubtitle = "A live summary of session activity derived from the mocked app state."
    override val navigationLabel = "Navigation"
    override val profileLabel = "Profile"
    override val languageLabel = "Language"
    override val logoutAction = "Log out"
    override val booksLabel = "Bookshelf"
    override val statsLabel = "Statistics"
    override val gridViewLabel = "Grid"
    override val listViewLabel = "List"
    override val downloadAction = "Download"
    override val lightweightDownloadAction = "Download lightweight book"
    override val fullDownloadAction = "Download full book"
    override val activeUserMetric = "Current active user"
    override val currentLanguageMetric = "Current language"
    override val loginCountMetric = "Number of logins"
    override val totalDownloadsMetric = "Total downloads"
    override val lightweightDownloadsMetric = "Lightweight downloads"
    override val fullDownloadsMetric = "Full downloads"
    override val lastDownloadedBookMetric = "Last downloaded book"
    override val simulatedErrorsMetric = "Simulated errors"
    override val lastErrorMetric = "Last error message"
    override val downloadsByBookTitle = "Downloads by book"
    override val noDownloadsYet = "No downloads yet"
    override val noErrorsYet = "No errors recorded"
    override val noActiveUser = "No active session"
    override val shelfOverviewLabel = "Responsive reader workspace"
    override val libraryCollectionLabel = "Curated digital collection"
    override val accountPreviewLabel = "Mock sign-in only"
    override val openNavigationMenu = "Open navigation menu"
    override val openLanguageMenu = "Choose language"
    override val openProfileMenu = "Open profile menu"
    override val showPassword = "Show password"
    override val hidePassword = "Hide password"

    override fun sectionTitle(section: AppSection): String = when (section) {
        AppSection.BOOKSHELF -> bookshelfTitle
        AppSection.STATISTICS -> statisticsTitle
    }

    override fun languageName(language: AppLanguage): String = when (language) {
        AppLanguage.ENGLISH -> "English"
        AppLanguage.SPANISH -> "Spanish"
    }

    override fun downloadTypeLabel(type: DownloadType): String = when (type) {
        DownloadType.LIGHTWEIGHT -> "lightweight"
        DownloadType.FULL -> "full"
    }

    override fun formatMessage(message: AppMessage): String = when (message) {
        is AppMessage.DownloadFailed -> "Could not download ${message.bookTitle}: ${message.reason}"
        is AppMessage.DownloadSucceeded -> "${message.bookTitle} ${downloadTypeLabel(message.type)} download queued."
        is AppMessage.LoginFailed -> message.reason
        is AppMessage.LoginSucceeded -> "Signed in as ${message.identifier}."
        is AppMessage.LogoutSucceeded -> "${message.identifier} signed out."
    }

    override fun downloadCountLabel(count: Int): String = "$count download${if (count == 1) "" else "s"}"

    override fun lastDownloadedBookLabel(bookTitle: String?): String = bookTitle ?: noDownloadsYet

    override fun lastErrorLabel(message: String?): String = message ?: noErrorsYet

    override fun activeUserLabel(user: String?): String = user ?: noActiveUser
}

private data object SpanishStrings : AppStrings {
    override val appTitle = "Shelfspace"
    override val loginEyebrow = "Biblioteca digital"
    override val loginTitle = "Bienvenido"
    override val loginSubtitle = "Usa una cuenta simulada para entrar en el espacio principal."
    override val identifierLabel = "Nombre o correo"
    override val passwordLabel = "Contraseña"
    override val loginAction = "Iniciar sesión"
    override val bookshelfTitle = "Biblioteca"
    override val bookshelfSubtitle = "Explora libros de prueba, cambia la vista y lanza descargas simuladas."
    override val statisticsTitle = "Estadísticas"
    override val statisticsSubtitle = "Resumen en vivo de la actividad de la sesión usando estado local."
    override val navigationLabel = "Navegación"
    override val profileLabel = "Perfil"
    override val languageLabel = "Idioma"
    override val logoutAction = "Cerrar sesión"
    override val booksLabel = "Biblioteca"
    override val statsLabel = "Estadísticas"
    override val gridViewLabel = "Cuadrícula"
    override val listViewLabel = "Lista"
    override val downloadAction = "Descargar"
    override val lightweightDownloadAction = "Descargar libro ligero"
    override val fullDownloadAction = "Descargar libro completo"
    override val activeUserMetric = "Usuario activo"
    override val currentLanguageMetric = "Idioma actual"
    override val loginCountMetric = "Número de inicios"
    override val totalDownloadsMetric = "Descargas totales"
    override val lightweightDownloadsMetric = "Descargas ligeras"
    override val fullDownloadsMetric = "Descargas completas"
    override val lastDownloadedBookMetric = "Último libro descargado"
    override val simulatedErrorsMetric = "Errores simulados"
    override val lastErrorMetric = "Último mensaje de error"
    override val downloadsByBookTitle = "Descargas por libro"
    override val noDownloadsYet = "Aún no hay descargas"
    override val noErrorsYet = "No hay errores registrados"
    override val noActiveUser = "No hay sesión activa"
    override val shelfOverviewLabel = "Espacio de lectura adaptable"
    override val libraryCollectionLabel = "Colección digital curada"
    override val accountPreviewLabel = "Inicio de sesión simulado"
    override val openNavigationMenu = "Abrir menú de navegación"
    override val openLanguageMenu = "Elegir idioma"
    override val openProfileMenu = "Abrir menú de perfil"
    override val showPassword = "Mostrar contraseña"
    override val hidePassword = "Ocultar contraseña"

    override fun sectionTitle(section: AppSection): String = when (section) {
        AppSection.BOOKSHELF -> bookshelfTitle
        AppSection.STATISTICS -> statisticsTitle
    }

    override fun languageName(language: AppLanguage): String = when (language) {
        AppLanguage.ENGLISH -> "Inglés"
        AppLanguage.SPANISH -> "Español"
    }

    override fun downloadTypeLabel(type: DownloadType): String = when (type) {
        DownloadType.LIGHTWEIGHT -> "ligera"
        DownloadType.FULL -> "completa"
    }

    override fun formatMessage(message: AppMessage): String = when (message) {
        is AppMessage.DownloadFailed -> "No se pudo descargar ${message.bookTitle}: ${message.reason}"
        is AppMessage.DownloadSucceeded -> "Se encoló la descarga ${downloadTypeLabel(message.type)} de ${message.bookTitle}."
        is AppMessage.LoginFailed -> message.reason
        is AppMessage.LoginSucceeded -> "Sesión iniciada como ${message.identifier}."
        is AppMessage.LogoutSucceeded -> "${message.identifier} cerró la sesión."
    }

    override fun downloadCountLabel(count: Int): String = "$count descarga${if (count == 1) "" else "s"}"

    override fun lastDownloadedBookLabel(bookTitle: String?): String = bookTitle ?: noDownloadsYet

    override fun lastErrorLabel(message: String?): String = message ?: noErrorsYet

    override fun activeUserLabel(user: String?): String = user ?: noActiveUser
}
