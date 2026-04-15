package ni.edu.aum.practicagrupal.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

// ✅ IMPORTS CORREGIDOS: Sin Room y con las rutas correctas
import ni.edu.aum.practicagrupal.model.TaskState
import ni.edu.aum.practicagrupal.model.Task
import ni.edu.aum.practicagrupal.ui.components.TaskListItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MinimalistTaskScreen() {
    var taskInput by remember { mutableStateOf("") }
    var dynamicMessage by remember { mutableStateOf("Tus tareas aparecerán aquí.") }

    val taskList = remember { mutableStateListOf<Task>() }
    var taskIdCounter by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp)
    ) {
        Spacer(modifier = Modifier.height(56.dp))
        Text(
            text = "Mis",
            style = MaterialTheme.typography.displaySmall,
            color = MaterialTheme.colorScheme.onBackground,
            fontWeight = FontWeight.Light
        )
        Text(
            text = "Proyectos",
            style = MaterialTheme.typography.displaySmall,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = taskInput,
            onValueChange = {
                taskInput = it
                dynamicMessage = if (it.isNotEmpty()) "Presiona '+' para guardar..." else "Tus tareas aparecerán aquí."
            },
            label = { Text("¿Qué tienes pendiente?") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            trailingIcon = {
                if (taskInput.isNotBlank()) {
                    IconButton(onClick = {
                        taskList.add(Task(id = taskIdCounter++, name = taskInput))
                        taskInput = ""
                        dynamicMessage = "Tarea guardada en espera."
                    }) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Guardar tarea",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = dynamicMessage,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.outline,
            modifier = Modifier.padding(start = 8.dp)
        )

        Spacer(modifier = Modifier.height(32.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(taskList, key = { it.id }) { task ->
                TaskListItem(
                    task = task,
                    onTaskClick = {
                        val index = taskList.indexOf(task)
                        if (index != -1) {
                            // ✅ Lógica de estados limpia, sin el else
                            val nextState = when (task.state) {
                                TaskState.PENDING -> TaskState.IN_PROGRESS
                                TaskState.IN_PROGRESS -> TaskState.COMPLETED
                                TaskState.COMPLETED -> TaskState.PENDING
                            }
                            taskList[index] = task.copy(state = nextState)
                        }
                    }
                )
            }
        }
    }
}