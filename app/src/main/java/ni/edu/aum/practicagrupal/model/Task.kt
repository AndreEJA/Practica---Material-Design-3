package ni.edu.aum.practicagrupal.model

// Definimos los 3 estados posibles
enum class TaskState(val label: String) {
    PENDING("En espera"),
    IN_PROGRESS("En proceso"),
    COMPLETED("Finalizado")
}

// Nuestra tarea ahora es un objeto complejo
data class Task(
    val id: Int,
    val name: String,
    var state: TaskState = TaskState.PENDING
)