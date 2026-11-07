package nl.project.todo_list_be.exception

class TodoNotFoundException(id: Int) : RuntimeException("Todo with id $id not found")
