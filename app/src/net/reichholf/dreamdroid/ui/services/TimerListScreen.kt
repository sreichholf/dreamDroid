package net.reichholf.dreamdroid.ui.services

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.unit.dp
import net.reichholf.dreamdroid.ui.compose.ListRow

private val TimerStateBarWidth = 4.dp

@Composable
fun TimerListScreen(
    items: List<TimerListItem>,
    onItemClick: (TimerListItem) -> Unit,
    modifier: Modifier = Modifier,
    selectedIndex: Int? = null
) {
    LazyColumn(modifier.fillMaxSize()) {
        items(items, key = { it.index }) { item ->
            TimerRow(item, selected = item.index == selectedIndex, onClick = { onItemClick(item) })
        }
    }
}

@Composable
private fun TimerRow(item: TimerListItem, selected: Boolean, onClick: () -> Unit) {
    val stateColor = timerStateColor(item.stateColor)
    ListRow(
        selected = selected,
        headlineContent = {
            Text(
                text = item.name,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        },
        supportingContent = {
            Column {
                Text(
                    text = item.serviceName,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "${item.begin} – ${item.end}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "${item.action}  ${item.state}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        },
        onClick = onClick,
        modifier = Modifier
            .drawWithContent {
                drawContent()
                drawRect(stateColor, size = Size(TimerStateBarWidth.toPx(), size.height))
            }
    )
}

@Composable
private fun timerStateColor(stateId: Int): Color {
    val dark = MaterialTheme.colorScheme.background.luminance() < 0.5f
    return Color(timerStateMarkerArgb(stateId, dark))
}

internal fun timerStateMarkerArgb(stateId: Int, dark: Boolean): Int {
    val color = when (stateId) {
        0 -> if (dark) 0xFFFFEB3B else 0xFFA67C00
        1 -> if (dark) 0xFFFFB74D else 0xFFE65100
        2 -> if (dark) 0xFF81C784 else 0xFF2E7D32
        3 -> if (dark) 0xFF64B5F6 else 0xFF1565C0
        else -> if (dark) 0xFFBDBDBD else 0xFF616161
    }
    return color.toInt()
}
