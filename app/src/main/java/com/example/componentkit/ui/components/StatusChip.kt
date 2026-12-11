package com.example.componentkit.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.componentkit.ui.theme.AppTheme

enum class Status { Pending, Active, Done }

@Composable
fun StatusChip(status: Status, modifier: Modifier = Modifier) {
    val target = when (status) {
        Status.Pending -> MaterialTheme.colorScheme.secondaryContainer
        Status.Active -> MaterialTheme.colorScheme.primaryContainer
        Status.Done -> MaterialTheme.colorScheme.tertiaryContainer
    }
    val container by animateColorAsState(targetValue = target, label = "chipColor")
    Text(
        text = status.name,
        style = MaterialTheme.typography.labelLarge,
        color = contentColorFor(container),
        modifier = modifier
            .background(container, CircleShape)
            .padding(horizontal = 12.dp, vertical = 6.dp)
    )
}

@ThemePreviews
@Composable
private fun StatusChipPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(16.dp)
            ) {
                StatusChip(Status.Pending)
                StatusChip(Status.Active)
                StatusChip(Status.Done)
            }
        }
    }
}