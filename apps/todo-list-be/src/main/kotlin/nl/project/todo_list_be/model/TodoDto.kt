package nl.project.todo_list_be.model

data class TodoDto(val title: String, val description: String= "", val completed: Boolean = false)
