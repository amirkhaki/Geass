package ir.amirkhaki.geass

import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import org.jetbrains.compose.ui.tooling.preview.Preview
import ir.amirkhaki.geass.ui.GeassApp
import ir.amirkhaki.geass.ui.theme.GeassTheme

@Composable
@Preview
fun App() {
    var isDarkMode by remember { mutableStateOf(false) }
    
    GeassTheme(darkTheme = isDarkMode) {
        GeassApp(
            isDarkMode = isDarkMode,
            onToggleDarkMode = { isDarkMode = !isDarkMode }
        )
    }
}