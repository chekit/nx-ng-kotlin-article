package nl.project.todo_list_be.service

import nl.project.todo_list_be.model.Todo
import nl.project.todo_list_be.model.TodoDto
import nl.project.todo_list_be.repository.TodoRepository
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.server.ResponseStatusException

@Service
@Transactional
class TodoService(val todoRepository: TodoRepository) {
  @Transactional(readOnly = true)
  fun getTodoList(): MutableList<Todo> = todoRepository.getAll().toMutableList()

  @Transactional(readOnly = true)
  fun getTodoById(id: Int): Todo? = todoRepository.get(id)

  fun addTodo(data: TodoDto): Boolean = todoRepository.add(data)

  fun updateTodoById(id: Int, data: TodoDto): Todo? {
    val todo = todoRepository.get(id)

    if (todo != null) {
      data.title.let { todo.title = it }
      data.description?.let { todo.description = it }
      data.done?.let { todo.done = it }

      return todoRepository.update(id, todo);
    } else {
      throw ResponseStatusException(HttpStatus.NO_CONTENT, "Todo with id $id does not exist")
    }
  }

  fun deleteTodoById(id: Int): Boolean = todoRepository.delete(id)
}

