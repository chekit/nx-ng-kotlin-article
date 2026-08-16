package nl.project.todo_list_be.model

import jakarta.persistence.*

@Entity
@Table(name = "todos")
data class Todo(
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  var id: Int = 0,

  @Column(nullable = false, length = 100)
  var title: String,

  @Column(nullable = false, length = 100)
  var description: String = "",

  @Column(nullable = false)
  var done: Boolean = false
)
