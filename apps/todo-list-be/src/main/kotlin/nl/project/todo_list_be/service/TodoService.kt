package nl.project.todo_list_be.service

import nl.project.todo_list_be.exception.TodoNotFoundException
import nl.project.todo_list_be.model.CreateTodoDto
import nl.project.todo_list_be.model.Todo
import nl.project.todo_list_be.model.UpdateTodoDto
import nl.project.todo_list_be.model.toEntity
import nl.project.todo_list_be.repository.TodoRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional
class TodoService(val todoRepository: TodoRepository) {
  @Transactional(readOnly = true)
  fun getTodoList(): List<Todo> = todoRepository.findAll()

  @Transactional(readOnly = true)
  fun getTodoById(id: Int): Todo = todoRepository.findById(id)
    .orElseThrow { TodoNotFoundException(id) }

  fun addTodo(data: CreateTodoDto): Todo = todoRepository.save(data.toEntity())

  fun updateTodoById(id: Int, data: UpdateTodoDto): Todo {
    val todo = todoRepository.findById(id)
      .orElseThrow { TodoNotFoundException(id) }

    data.title.let { todo.title = it ?: todo.title }
    data.description?.let { todo.description = it ?: todo.description }
    data.done?.let { todo.done = it }

    return todoRepository.save(todo)
  }

  fun deleteTodoById(id: Int): Unit {
    val todo = getTodoById(id)
    todoRepository.delete(todo)
  }
}

