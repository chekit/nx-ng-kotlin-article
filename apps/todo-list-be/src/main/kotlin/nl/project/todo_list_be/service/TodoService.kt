package nl.project.todo_list_be.service

import nl.project.todo_list_be.model.Todo
import nl.project.todo_list_be.model.TodoDto
import nl.project.todo_list_be.repository.TodoRepository
import org.springframework.stereotype.Service

@Service
class TodoService(val todoRepository: TodoRepository) {
  fun getTodoList(): MutableList<Todo> = todoRepository.getAll()
  fun getTodoById(id: Int): Todo? = todoRepository.get(id)
  fun addTodo(data: TodoDto): Boolean = todoRepository
      .add(Todo(id = getTodoList().size + 1, title = data.title, description = data.description, completed = data.completed))
  fun updateTodoById(id: Int, data: TodoDto): Todo? = todoRepository.update(id, data)
  fun deleteTodoById(id: Int): Boolean = todoRepository.delete(id)
}

