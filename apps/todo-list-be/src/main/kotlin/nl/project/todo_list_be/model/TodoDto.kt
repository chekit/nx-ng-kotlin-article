package nl.project.todo_list_be.model

data class TodoDto(var title: String? = null, var description: String? = null, var completed: Boolean? = null)
