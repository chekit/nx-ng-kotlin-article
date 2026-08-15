package nl.project.todo_list_be.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import org.springframework.context.annotation.Profile

@Entity
@Table(name = "todos")
data class Todo(
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  val id: Int = 0,

  @Column(nullable = false, length = 100)
  var title: String,

  @Column(nullable = false, length = 100)
  var description: String = "",

  @Column(nullable = false)
  var done: Boolean = false
)
