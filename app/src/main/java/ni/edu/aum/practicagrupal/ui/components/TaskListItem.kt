package ni.edu.aum.practicagrupal.ui.components

// 1. Imports de Jetpack Compose (Diseño, Modificadores, Material 3)
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp

// 2. Tus propios imports correctos (Modelos y Estados)
import ni.edu.aum.practicagrupal.model.Task
import ni.edu.aum.practicagrupal.model.TaskState // ✅ Este es el tuyo, no el de Firebase

@Composable
fun TaskListItem(
    task: Task,
    onTaskClick: () -> Unit
) {
    // Definimos el estilo visual dependiendo del estado de la tarea
    val (dotColor, textColor, textDecoration) = when (task.state) {
        TaskState.PENDING -> Triple(
            MaterialTheme.colorScheme.outlineVariant,
            MaterialTheme.colorScheme.onSurface,
            TextDecoration.None
        )
        TaskState.IN_PROGRESS -> Triple(
            MaterialTheme.colorScheme.tertiary, // Un color de acento
            MaterialTheme.colorScheme.onSurface,
            TextDecoration.None
        )
        TaskState.COMPLETED -> Triple(
            MaterialTheme.colorScheme.primary,
            MaterialTheme.colorScheme.outline, // Texto más apagado
            TextDecoration.LineThrough // Tachado
        )
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            // Hacemos que toda la tarjeta sea clickable para cambiar el estado
            .clickable { onTaskClick() },
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // El indicador minimalista (un círculo de color)
            Box(
                modifier = Modifier
                    .size(16.dp)
                    .clip(CircleShape)
                    .background(dotColor)
            )
            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = task.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = textColor,
                    textDecoration = textDecoration,
                    fontWeight = FontWeight.Normal
                )
                // Subtítulo pequeño indicando el estado actual
                Text(
                    text = task.state.label,
                    style = MaterialTheme.typography.labelSmall,
                    color = dotColor
                )
            }
        }
    }
}