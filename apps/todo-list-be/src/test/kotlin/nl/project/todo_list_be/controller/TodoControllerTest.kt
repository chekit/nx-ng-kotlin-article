package nl.project.todo_list_be.controller

import nl.project.todo_list_be.exception.GlobalExceptionHandler
import nl.project.todo_list_be.exception.TodoNotFoundException
import nl.project.todo_list_be.model.CreateTodoDto
import nl.project.todo_list_be.model.Todo
import nl.project.todo_list_be.model.UpdateTodoDto
import nl.project.todo_list_be.service.TodoService
import org.junit.jupiter.api.Test
import org.mockito.ArgumentMatchers.any
import org.mockito.ArgumentMatchers.eq
import org.mockito.BDDMockito.given
import org.mockito.BDDMockito.willDoNothing
import org.mockito.BDDMockito.willThrow
import org.mockito.Mockito.verify
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest
import org.springframework.context.annotation.Import
import org.springframework.http.MediaType
import org.springframework.test.context.bean.override.mockito.MockitoBean
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status

import nl.project.todo_list_be.config.WebConfig

@WebMvcTest(TodoController::class)
@Import(GlobalExceptionHandler::class, WebConfig::class)
class TodoControllerTest {

  @Autowired
  private lateinit var mockMvc: MockMvc

  @MockitoBean
  private lateinit var todoService: TodoService

  @Suppress("UNCHECKED_CAST")
  private fun <T> anyNonNull(): T = any<T>() ?: (null as T)

  @Test
  fun `getTodos should return list of todos with 200 OK`() {
    val todos = listOf(
      Todo(id = 1, title = "Task 1", description = "Desc 1", done = false),
      Todo(id = 2, title = "Task 2", description = "Desc 2", done = true)
    )
    given(todoService.getTodoList()).willReturn(todos)

    mockMvc.perform(get("/api/todos"))
      .andExpect(status().isOk)
      .andExpect(jsonPath("$.length()").value(2))
      .andExpect(jsonPath("$[0].id").value(1))
      .andExpect(jsonPath("$[0].title").value("Task 1"))
      .andExpect(jsonPath("$[0].description").value("Desc 1"))
      .andExpect(jsonPath("$[0].done").value(false))
      .andExpect(jsonPath("$[1].id").value(2))
      .andExpect(jsonPath("$[1].title").value("Task 2"))
      .andExpect(jsonPath("$[1].description").value("Desc 2"))
      .andExpect(jsonPath("$[1].done").value(true))

    verify(todoService).getTodoList()
  }

  @Test
  fun `getTodos with trailing slash should return list of todos with 200 OK`() {
    given(todoService.getTodoList()).willReturn(emptyList())

    mockMvc.perform(get("/api/todos/"))
      .andExpect(status().isOk)
      .andExpect(jsonPath("$.length()").value(0))

    verify(todoService).getTodoList()
  }

  @Test
  fun `getTodoById should return todo when found with 200 OK`() {
    val todo = Todo(id = 1, title = "Test Todo", description = "Test Description", done = false)
    given(todoService.getTodoById(1)).willReturn(todo)

    mockMvc.perform(get("/api/todos/1"))
      .andExpect(status().isOk)
      .andExpect(jsonPath("$.id").value(1))
      .andExpect(jsonPath("$.title").value("Test Todo"))
      .andExpect(jsonPath("$.description").value("Test Description"))
      .andExpect(jsonPath("$.done").value(false))

    verify(todoService).getTodoById(1)
  }

  @Test
  fun `getTodoById should return 404 Not Found when todo does not exist`() {
    given(todoService.getTodoById(99)).willThrow(TodoNotFoundException(99))

    mockMvc.perform(get("/api/todos/99"))
      .andExpect(status().isNotFound)
      .andExpect(jsonPath("$.status").value(404))
      .andExpect(jsonPath("$.error").value("Not Found"))
      .andExpect(jsonPath("$.message").value("Todo with id 99 not found"))
      .andExpect(jsonPath("$.timestamp").exists())

    verify(todoService).getTodoById(99)
  }

  @Test
  fun `addTodo should create todo and return 201 Created`() {
    val created = Todo(id = 1, title = "New Task", description = "Details", done = false)
    given(todoService.addTodo(anyNonNull())).willReturn(created)

    val requestJson = """
      {
        "title": "New Task",
        "description": "Details",
        "done": false
      }
    """.trimIndent()

    mockMvc.perform(
      post("/api/todos")
        .contentType(MediaType.APPLICATION_JSON)
        .content(requestJson)
    )
      .andExpect(status().isCreated)
      .andExpect(jsonPath("$.id").value(1))
      .andExpect(jsonPath("$.title").value("New Task"))
      .andExpect(jsonPath("$.description").value("Details"))
      .andExpect(jsonPath("$.done").value(false))

    verify(todoService).addTodo(anyNonNull())
  }

  @Test
  fun `addTodo should return 400 Bad Request when title is blank`() {
    val invalidJson = """
      {
        "title": "",
        "description": "Details",
        "done": false
      }
    """.trimIndent()

    mockMvc.perform(
      post("/api/todos")
        .contentType(MediaType.APPLICATION_JSON)
        .content(invalidJson)
    )
      .andExpect(status().isBadRequest)
      .andExpect(jsonPath("$.status").value(400))
      .andExpect(jsonPath("$.error").value("Bad Request"))
      .andExpect(jsonPath("$.message").value(org.hamcrest.Matchers.containsString("title: Title can't be blank")))
  }

  @Test
  fun `addTodo should return 400 Bad Request when title exceeds 100 characters`() {
    val longTitle = "A".repeat(101)
    val invalidJson = """
      {
        "title": "$longTitle",
        "description": "Details",
        "done": false
      }
    """.trimIndent()

    mockMvc.perform(
      post("/api/todos")
        .contentType(MediaType.APPLICATION_JSON)
        .content(invalidJson)
    )
      .andExpect(status().isBadRequest)
      .andExpect(jsonPath("$.status").value(400))
      .andExpect(jsonPath("$.error").value("Bad Request"))
      .andExpect(jsonPath("$.message").value(org.hamcrest.Matchers.containsString("title: Title can't exceed 100 characters")))
  }

  @Test
  fun `updateTodo should update fields and return 200 OK`() {
    val updated = Todo(id = 1, title = "Updated Title", description = "Updated Description", done = true)
    given(todoService.updateTodoById(eq(1), anyNonNull())).willReturn(updated)

    val updateJson = """
      {
        "title": "Updated Title",
        "description": "Updated Description",
        "done": true
      }
    """.trimIndent()

    mockMvc.perform(
      patch("/api/todos/1")
        .contentType(MediaType.APPLICATION_JSON)
        .content(updateJson)
    )
      .andExpect(status().isOk)
      .andExpect(jsonPath("$.id").value(1))
      .andExpect(jsonPath("$.title").value("Updated Title"))
      .andExpect(jsonPath("$.description").value("Updated Description"))
      .andExpect(jsonPath("$.done").value(true))

    verify(todoService).updateTodoById(eq(1), anyNonNull())
  }

  @Test
  fun `updateTodo should return 404 Not Found when todo does not exist`() {
    given(todoService.updateTodoById(eq(99), anyNonNull())).willThrow(TodoNotFoundException(99))

    val updateJson = """
      {
        "title": "Non-existent"
      }
    """.trimIndent()

    mockMvc.perform(
      patch("/api/todos/99")
        .contentType(MediaType.APPLICATION_JSON)
        .content(updateJson)
    )
      .andExpect(status().isNotFound)
      .andExpect(jsonPath("$.status").value(404))
      .andExpect(jsonPath("$.error").value("Not Found"))
      .andExpect(jsonPath("$.message").value("Todo with id 99 not found"))

    verify(todoService).updateTodoById(eq(99), anyNonNull())
  }

  @Test
  fun `updateTodo should return 400 Bad Request when description exceeds 100 characters`() {
    val longDescription = "D".repeat(101)
    val invalidJson = """
      {
        "description": "$longDescription"
      }
    """.trimIndent()

    mockMvc.perform(
      patch("/api/todos/1")
        .contentType(MediaType.APPLICATION_JSON)
        .content(invalidJson)
    )
      .andExpect(status().isBadRequest)
      .andExpect(jsonPath("$.status").value(400))
      .andExpect(jsonPath("$.error").value("Bad Request"))
      .andExpect(jsonPath("$.message").value(org.hamcrest.Matchers.containsString("description: Description can't exceed 100 characters")))
  }

  @Test
  fun `removeTodo should return 204 No Content when successful`() {
    willDoNothing().given(todoService).deleteTodoById(1)

    mockMvc.perform(delete("/api/todos/1"))
      .andExpect(status().isNoContent)

    verify(todoService).deleteTodoById(1)
  }

  @Test
  fun `removeTodo should return 404 Not Found when todo does not exist`() {
    willThrow(TodoNotFoundException(99)).given(todoService).deleteTodoById(99)

    mockMvc.perform(delete("/api/todos/99"))
      .andExpect(status().isNotFound)
      .andExpect(jsonPath("$.status").value(404))
      .andExpect(jsonPath("$.error").value("Not Found"))
      .andExpect(jsonPath("$.message").value("Todo with id 99 not found"))

    verify(todoService).deleteTodoById(99)
  }
}
