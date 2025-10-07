package ir.amirkhaki.geass.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ir.amirkhaki.geass.ui.components.Header
import ir.amirkhaki.geass.ui.components.Toolbox
import ir.amirkhaki.geass.ui.components.DiagramCanvas
import ir.amirkhaki.geass.ui.components.PropertiesPanel

@Composable
fun GeassApp(
    isDarkMode: Boolean,
    onToggleDarkMode: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Header(
            isDarkMode = isDarkMode,
            onToggleDarkMode = onToggleDarkMode
        )
        
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Toolbox(modifier = Modifier.width(320.dp))
            DiagramCanvas(modifier = Modifier.weight(1f))
            PropertiesPanel(modifier = Modifier.width(320.dp))
        }
    }
}
