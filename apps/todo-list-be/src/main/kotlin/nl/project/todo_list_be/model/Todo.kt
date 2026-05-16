package nl.project.todo_list_be.model

data class Todo(val id: Int, var title: String, var description: String = "", var completed: Boolean = false) {
}
