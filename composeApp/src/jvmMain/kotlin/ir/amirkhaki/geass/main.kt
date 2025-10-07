package ir.amirkhaki.geass

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.WindowState
import androidx.compose.ui.unit.dp

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Geass",
        state = WindowState(width = 1400.dp, height = 900.dp)
    ) {
        App()
    }
}