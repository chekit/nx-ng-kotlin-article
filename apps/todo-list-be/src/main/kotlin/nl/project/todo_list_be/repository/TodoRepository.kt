package nl.project.todo_list_be.repository

import nl.project.todo_list_be.model.Todo
import nl.project.todo_list_be.model.TodoDto
import org.springframework.stereotype.Repository

@Repository
class TodoRepository {
  private val dataSource = mutableListOf<Todo>(Todo(0, "Test", "Test description", false));

  fun getAll() = dataSource
  fun get(id: Int) = dataSource.find { it.id == id }
  fun add(data: Todo) = dataSource.add(data)
  fun update(id: Int, data: TodoDto) = dataSource.find { it.id == id }?.apply {
    title = if (title == data.title) title else data.title;
    description = if (description == data.description) description else data.description;
    completed = if (completed == data.completed) completed else data.completed;
  }
  fun delete(id: Int) = dataSource.removeIf { it.id == id }
}
