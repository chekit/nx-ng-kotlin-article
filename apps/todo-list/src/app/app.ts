import { AsyncPipe } from '@angular/common';
import { Component, inject, signal } from '@angular/core';
import { RouterModule } from '@angular/router';
import { Button, TodoForm, TodoItem } from '@nx-ng-kotlin/components';
import { TodoService } from '@nx-ng-kotlin/services';

@Component({
  selector: 'app-root',
  templateUrl: './app.html',
  styleUrl: './app.scss',
  imports: [RouterModule, TodoItem, AsyncPipe, TodoForm, Button],
})
export class App {
  private todoService = inject(TodoService);

  protected todos$ = this.todoService.getTodos();
  protected showForm = signal(false);

  protected addNewTodo(): void {
    this.showForm.set(true);
  }

  protected onCancelForm(): void {
    this.showForm.set(false);
  }
}
