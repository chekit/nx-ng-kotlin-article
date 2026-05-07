package nl.project.todo_list_be

import org.junit.jupiter.api.Test
import org.springframework.boot.test.context.SpringBootTest

import org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class TodoListApplicationTests {

	@Test
	fun contextLoads() {
		val a = 10;
		val b = a * 20;

		assertThat(b).isEqualTo(200);
	}

}
