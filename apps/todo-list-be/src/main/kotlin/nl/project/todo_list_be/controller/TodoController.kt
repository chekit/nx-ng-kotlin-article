package nl.project.todo_list_be.controller

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/todos")
class TodoController {
  @GetMapping("/", "")
  fun getTodos(): String = "Greetings from Spring Boot!"
}
