package nl.project.todo_list_be.controller

import jakarta.validation.Valid
import nl.project.todo_list_be.model.Todo
import nl.project.todo_list_be.model.TodoDto
import nl.project.todo_list_be.service.TodoService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/todos")
class TodoController(val todoService: TodoService) {
  @GetMapping("/", "")
  fun getTodos(): List<Todo> = todoService.getTodoList()

  @GetMapping("/{id}")
  fun getTodo(@PathVariable id: Int): Todo = todoService.getTodoById(id)

  @PostMapping("/", "")
  @ResponseStatus(HttpStatus.CREATED)
  fun addTodo(@Valid @RequestBody todo: TodoDto): Boolean = todoService.addTodo(todo)

  @PatchMapping("/{id}")
  fun updateTodo(@PathVariable id: Int, @Valid @RequestBody todo: TodoDto): Todo = todoService.updateTodoById(id, todo)

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  fun removeTodo(@PathVariable id: Int): Boolean = todoService.deleteTodoById(id)
}
