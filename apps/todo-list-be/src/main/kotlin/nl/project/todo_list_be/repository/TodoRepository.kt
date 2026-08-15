package nl.project.todo_list_be.repository

import nl.project.todo_list_be.model.Todo
import org.springframework.data.jpa.repository.JpaRepository

interface TodoRepository : JpaRepository<Todo, Int> {}
