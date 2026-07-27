package nl.project.todo_list_be.repository

import nl.project.todo_list_be.model.Todo
import nl.project.todo_list_be.model.TodoDto
import org.springframework.stereotype.Repository

@Repository
class TodoRepository {
  private val dataSource = mutableListOf<Todo>(Todo(0, "Test", "Test description", false));

  fun getAll() = dataSource
  fun get(id: Int) = dataSource.find { it.id == id }
  fun add(data: TodoDto): Boolean {
    val nextId = getAll().size + 1;
    val title = data.title!!;
    val description = data.description.orEmpty();
    val completed = data.completed ?: false;

    val todo = Todo(nextId, title, description, completed);

    return dataSource.add(todo)
  }
  fun update(id: Int, data: Todo) = dataSource.find { it.id == id }?.apply {
    title = data.title;
    description = data.description;
    completed = data.completed;
  }
  fun delete(id: Int) = dataSource.removeIf { it.id == id }
}
