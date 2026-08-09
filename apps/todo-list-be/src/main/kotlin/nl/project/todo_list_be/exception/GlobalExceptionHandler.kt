package nl.project.todo_list_be.exception

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import java.time.LocalDateTime

data class ErrorResponse(
  val status: Int,
  val error: String,
  val message: String?,
  val timestamp: LocalDateTime = LocalDateTime.now()
)

@RestControllerAdvice
class GlobalExceptionHandler {

  @ExceptionHandler(TodoNotFoundException::class)
  fun handleNotFound(ex: TodoNotFoundException): ResponseEntity<ErrorResponse> {
    val error = ErrorResponse(
      status = HttpStatus.NOT_FOUND.value(),
      error = "Not Found",
      message = ex.message
    )
    return ResponseEntity(error, HttpStatus.NOT_FOUND)
  }

  @ExceptionHandler(MethodArgumentNotValidException::class)
  fun handleValidationErrors(ex: MethodArgumentNotValidException): ResponseEntity<ErrorResponse> {
    val message = ex.bindingResult.fieldErrors.joinToString(", ") { "${it.field}: ${it.defaultMessage}" }
    val error = ErrorResponse(
      status = HttpStatus.BAD_REQUEST.value(),
      error = "Bad Request",
      message = message
    )
    return ResponseEntity(error, HttpStatus.BAD_REQUEST)
  }
}
