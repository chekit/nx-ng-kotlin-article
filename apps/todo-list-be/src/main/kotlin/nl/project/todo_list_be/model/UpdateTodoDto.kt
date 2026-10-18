package nl.project.todo_list_be.model

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Size
import kotlin.js.JsExport

@JsExport
data class UpdateTodoDto (
  @field:Size(max = 100, message = "Title can't exceed 100 characters")
  var title: String? = null,

  @field:Size(max = 100, message = "Description can't exceed 100 characters")
  var description: String? = null,

  var done: Boolean? = null
)

fun UpdateTodoDto.toEntity() = Todo(
  title = this.title ?: "" ,
  description = this.description ?: "",
  done = this.done ?: false
)

