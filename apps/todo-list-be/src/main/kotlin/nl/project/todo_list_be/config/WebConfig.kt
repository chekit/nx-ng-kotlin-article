package nl.project.todo_list_be.config

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.web.filter.UrlHandlerFilter

@Configuration
class WebConfig {
  @Bean
  fun urlHandlerFilter(): UrlHandlerFilter =
    UrlHandlerFilter.trailingSlashHandler("/**").wrapRequest().build()
}
