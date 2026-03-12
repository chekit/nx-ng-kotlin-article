import { AsyncPipe } from '@angular/common';
import { Component, inject } from '@angular/core';
import { RouterModule } from '@angular/router';
import { TodoItem } from '@nx-ng-kotlin/components';
import { TodoService } from '@nx-ng-kotlin/services';

@Component({
  imports: [RouterModule, TodoItem, AsyncPipe],
  selector: 'app-root',
  templateUrl: './app.html',
  styleUrl: './app.scss',
})
export class App {
  private todoService = inject(TodoService);

  protected todos$ = this.todoService.getTodos();

  protected addNewTodo(): void {
    console.log('Add todo');
  }
}
