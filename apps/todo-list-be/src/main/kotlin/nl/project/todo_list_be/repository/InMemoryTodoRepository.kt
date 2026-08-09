package nl.project.todo_list_be.repository

import nl.project.todo_list_be.model.Todo
import nl.project.todo_list_be.model.TodoDto
import org.springframework.context.annotation.Profile
import org.springframework.stereotype.Repository

@Profile("local", "default")
@Repository
class InMemoryTodoRepository: TodoRepository {
  private val dataSource = mutableListOf<Todo>(Todo(0, "Test", "Test description", false));

  override fun getAll() = dataSource
  override fun get(id: Int) = dataSource.find { it.id == id }
  override fun add(data: TodoDto): Boolean {
    val nextId = getAll().size + 1;
    val title = data.title!!;
    val description = data.description.orEmpty();
    val completed = data.done ?: false;

    val todo = Todo(nextId, title, description, completed);

    return dataSource.add(todo)
  }
  override fun update(id: Int, data: Todo) = dataSource.find { it.id == id }?.apply {
    title = data.title;
    description = data.description;
    done = data.done;
  }
  override fun delete(id: Int) = dataSource.removeIf { it.id == id }
}
