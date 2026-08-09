package nl.project.todo_list_be.repository

import nl.project.todo_list_be.model.Todo
import nl.project.todo_list_be.model.TodoDto

class JpaTodoRepository : TodoRepository {
  override fun getAll(): List<Todo> {
    TODO("Not yet implemented")
  }

  override fun get(id: Int): Todo? {
    TODO("Not yet implemented")
  }

  override fun add(data: TodoDto): Boolean {
    TODO("Not yet implemented")
  }

  override fun update(id: Int, data: Todo): Todo? {
    TODO("Not yet implemented")
  }

  override fun delete(id: Int): Boolean {
    TODO("Not yet implemented")
  }
}
