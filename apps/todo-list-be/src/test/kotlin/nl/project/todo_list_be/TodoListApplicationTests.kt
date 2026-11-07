package nl.project.todo_list_be

import com.jayway.jsonpath.JsonPath
import nl.project.todo_list_be.repository.TodoRepository
import org.assertj.core.api.Assertions.assertThat
import org.hamcrest.Matchers.containsString
import org.hamcrest.Matchers.hasSize
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc
import org.springframework.http.MediaType
import org.springframework.test.context.ActiveProfiles
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
@AutoConfigureMockMvc
class TodoListApplicationTests {

  @Autowired
  private lateinit var mockMvc: MockMvc

  @Autowired
  private lateinit var todoRepository: TodoRepository

  @BeforeEach
  fun cleanDatabase() {
    todoRepository.deleteAll()
  }

  @Test
  fun contextLoads() {
    assertThat(todoRepository).isNotNull
  }

  @Test
  fun `should create and retrieve todo via API`() {
    val createJson = """
      {
        "title": "Integration Test Todo",
        "description": "Integration test description",
        "done": false
      }
    """.trimIndent()

    val postResult = mockMvc.perform(
      post("/api/todos")
        .contentType(MediaType.APPLICATION_JSON)
        .content(createJson)
    )
      .andExpect(status().isCreated)
      .andExpect(jsonPath("$.id").isNumber)
      .andExpect(jsonPath("$.title").value("Integration Test Todo"))
      .andExpect(jsonPath("$.description").value("Integration test description"))
      .andExpect(jsonPath("$.done").value(false))
      .andReturn()

    val responseBody = postResult.response.contentAsString
    val createdId: Int = JsonPath.read(responseBody, "$.id")

    mockMvc.perform(get("/api/todos/$createdId"))
      .andExpect(status().isOk)
      .andExpect(jsonPath("$.id").value(createdId))
      .andExpect(jsonPath("$.title").value("Integration Test Todo"))
      .andExpect(jsonPath("$.description").value("Integration test description"))
      .andExpect(jsonPath("$.done").value(false))

    mockMvc.perform(get("/api/todos"))
      .andExpect(status().isOk)
      .andExpect(jsonPath("$", hasSize<Any>(1)))
      .andExpect(jsonPath("$[0].id").value(createdId))
  }

  @Test
  fun `should partially update todo via API`() {
    val createJson = """
      {
        "title": "Initial Title",
        "description": "Initial Description",
        "done": false
      }
    """.trimIndent()

    val postResult = mockMvc.perform(
      post("/api/todos")
        .contentType(MediaType.APPLICATION_JSON)
        .content(createJson)
    )
      .andExpect(status().isCreated)
      .andReturn()

    val createdId: Int = JsonPath.read(postResult.response.contentAsString, "$.id")

    val patchJson = """
      {
        "title": "Updated Title",
        "done": true
      }
    """.trimIndent()

    mockMvc.perform(
      patch("/api/todos/$createdId")
        .contentType(MediaType.APPLICATION_JSON)
        .content(patchJson)
    )
      .andExpect(status().isOk)
      .andExpect(jsonPath("$.id").value(createdId))
      .andExpect(jsonPath("$.title").value("Updated Title"))
      .andExpect(jsonPath("$.description").value("Initial Description"))
      .andExpect(jsonPath("$.done").value(true))
  }

  @Test
  fun `should delete todo via API`() {
    val createJson = """
      {
        "title": "Todo to delete",
        "description": "Will be deleted",
        "done": false
      }
    """.trimIndent()

    val postResult = mockMvc.perform(
      post("/api/todos")
        .contentType(MediaType.APPLICATION_JSON)
        .content(createJson)
    )
      .andExpect(status().isCreated)
      .andReturn()

    val createdId: Int = JsonPath.read(postResult.response.contentAsString, "$.id")

    mockMvc.perform(delete("/api/todos/$createdId"))
      .andExpect(status().isNoContent)

    mockMvc.perform(get("/api/todos/$createdId"))
      .andExpect(status().isNotFound)
      .andExpect(jsonPath("$.status").value(404))
      .andExpect(jsonPath("$.error").value("Not Found"))
      .andExpect(jsonPath("$.message").value("Todo with id $createdId not found"))
  }

  @Test
  fun `should return 404 when requesting non-existent todo`() {
    mockMvc.perform(get("/api/todos/99999"))
      .andExpect(status().isNotFound)
      .andExpect(jsonPath("$.status").value(404))
      .andExpect(jsonPath("$.error").value("Not Found"))
      .andExpect(jsonPath("$.message").value("Todo with id 99999 not found"))
      .andExpect(jsonPath("$.timestamp").exists())
  }

  @Test
  fun `should return 400 when creating todo with invalid data`() {
    val invalidJson = """
      {
        "title": ""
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
      .andExpect(jsonPath("$.message", containsString("title: Title can't be blank")))
  }
}
