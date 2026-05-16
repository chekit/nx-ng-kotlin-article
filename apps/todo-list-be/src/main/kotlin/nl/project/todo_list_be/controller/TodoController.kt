package nl.project.todo_list_be.controller

import nl.project.todo_list_be.model.Todo
import nl.project.todo_list_be.model.TodoDto
import nl.project.todo_list_be.service.TodoService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/todos")
class TodoController(val todoService: TodoService) {
  @GetMapping("/", "")
  fun getTodos(): MutableList<Todo> = todoService.getTodoList()

  @GetMapping("/{id}")
  fun getTodo(@PathVariable id: Int): Todo? = todoService.getTodoById(id)

  @PostMapping("/", "")
  fun addTodo(@RequestBody todo: TodoDto): Boolean = todoService.addTodo(todo)

  @PatchMapping("/{id}")
  fun updateTodo(@PathVariable id: Int, @RequestBody todo: TodoDto): Todo? = todoService.updateTodoById(id, todo)

  @DeleteMapping("/{id}")
  fun removeTodo(@PathVariable id: Int): Boolean = todoService.deleteTodoById(id)
}
