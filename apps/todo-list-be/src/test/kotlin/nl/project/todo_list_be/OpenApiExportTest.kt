package nl.project.todo_list_be

import com.fasterxml.jackson.databind.SerializationFeature
import com.fasterxml.jackson.databind.ObjectMapper
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc
import org.springframework.test.context.ActiveProfiles
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status
import java.io.File

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
@AutoConfigureMockMvc
class OpenApiExportTest {

  @Autowired
  private lateinit var mockMvc: MockMvc

  private val prettyMapper = ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT)

  @Test
  fun `export openapi spec to file`() {
    val result = mockMvc.perform(get("/v3/api-docs"))
      .andExpect(status().isOk)
      .andReturn()

    val json = result.response.contentAsString
    val formatted = prettyMapper.writeValueAsString(prettyMapper.readTree(json))
    File("api/openapi.json").writeText(formatted)
  }
}
