package ua.edu.chnu.labo7

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import ua.edu.chnu.labo7.ui.root.AppScaffold

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Labo7 Cross Platform",
    ) {
        AppScaffold()
    }
}
