package nl.project.todo_list_be.model

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Size
import kotlin.js.JsExport

@JsExport
data class CreateTodoDto(
  @field:NotBlank(message = "Title can't be blank")
  @field:Size(max = 100, message = "Title can't exceed 100 characters")
  var title: String,

  @field:Size(max = 100, message = "Description can't exceed 100 characters")
  var description: String? = "",

  @field:NotNull(message = "Done field should be a boolean value") var done: Boolean? = false
)

fun CreateTodoDto.toEntity() = Todo(
  title = this.title,
  description = this.description ?: "",
  done = this.done ?: false
)
