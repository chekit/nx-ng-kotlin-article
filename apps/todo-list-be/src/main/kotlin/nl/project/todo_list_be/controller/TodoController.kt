package nl.project.todo_list_be.controller

import jakarta.validation.Valid
import nl.project.todo_list_be.model.CreateTodoDto
import nl.project.todo_list_be.model.Todo
import nl.project.todo_list_be.model.UpdateTodoDto
import nl.project.todo_list_be.service.TodoService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@CrossOrigin(origins = ["http://localhost:4200"])
@RestController
@RequestMapping("/api/todos")
class TodoController(val todoService: TodoService) {
  @GetMapping("/", "")
  fun getTodos(): List<Todo> = todoService.getTodoList()

  @GetMapping("/{id}")
  fun getTodo(@PathVariable id: Int): Todo = todoService.getTodoById(id)

  @PostMapping("/", "")
  @ResponseStatus(HttpStatus.CREATED)
  fun addTodo(@Valid @RequestBody todo: CreateTodoDto): Todo = todoService.addTodo(todo)

  @PatchMapping("/{id}")
  fun updateTodo(@PathVariable id: Int, @Valid @RequestBody todo: UpdateTodoDto): Todo =
    todoService.updateTodoById(id, todo)

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  fun removeTodo(@PathVariable id: Int): Unit = todoService.deleteTodoById(id)
}
