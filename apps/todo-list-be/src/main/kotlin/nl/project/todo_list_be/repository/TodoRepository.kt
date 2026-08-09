package nl.project.todo_list_be.repository

import nl.project.todo_list_be.model.Todo
import nl.project.todo_list_be.model.TodoDto

interface TodoRepository  {
  fun getAll(): List<Todo>
  fun get(id: Int): Todo?
  fun add(data: TodoDto): Boolean
  fun update(id: Int, data: Todo): Todo?
  fun delete(id: Int): Boolean
}
