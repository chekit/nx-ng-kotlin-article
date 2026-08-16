package nl.project.todo_list_be.service

import nl.project.todo_list_be.model.Todo
import nl.project.todo_list_be.model.TodoDto
import nl.project.todo_list_be.model.toEntity
import nl.project.todo_list_be.repository.TodoRepository
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.server.ResponseStatusException

@Service
@Transactional
class TodoService(val todoRepository: TodoRepository) {
  @Transactional(readOnly = true)
  fun getTodoList(): List<Todo> = todoRepository.findAll()

  @Transactional(readOnly = true)
  fun getTodoById(id: Int): Todo = todoRepository.findById(id)
    .orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "Todo with id $id does not exist") }

  fun addTodo(data: TodoDto): Boolean = todoRepository.save(data.toEntity()).let { true }

  fun updateTodoById(id: Int, data: TodoDto): Todo {
    val todo = todoRepository.findById(id)
      .orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "Todo with id $id does not exist") }

    data.title.let { todo.title = it }
    data.description?.let { todo.description = it }
    data.done?.let { todo.done = it }

    return todoRepository.save(todo)
  }

  fun deleteTodoById(id: Int): Boolean {
    val todo = getTodoById(id)
    todoRepository.delete(todo)
    return true
  }
}

