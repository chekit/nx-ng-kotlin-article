import { AsyncPipe } from '@angular/common';
import { Component, DestroyRef, effect, inject, signal } from '@angular/core';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { RouterModule } from '@angular/router';
import { Button, ServiceMessageComponent, TodoForm, TodoItem } from '@nx-ng-kotlin/components';
import { GlobalErrorService, ToDo, TodoService } from '@nx-ng-kotlin/services';
import { startWith, Subject, switchMap } from 'rxjs';

@Component({
  selector: 'app-root',
  templateUrl: './app.html',
  styleUrl: './app.scss',
  imports: [RouterModule, TodoItem, AsyncPipe, TodoForm, Button, ServiceMessageComponent],
})
export class App {
  protected globalErrorService = inject(GlobalErrorService);

  private todoService = inject(TodoService);
  private destroyRef = inject(DestroyRef);

  private updateData = new Subject<boolean>();

  protected data$ = this.updateData.pipe(
    startWith([]),
    switchMap(() => this.todoService.getTodos()),
    takeUntilDestroyed(),
  );
  protected showForm = signal(false);

  constructor() {
    effect(() => {
      const error = this.globalErrorService.error();

      if (error) {
        setTimeout(() => this.globalErrorService.resetError(), 3000);
      }
    });
  }

  protected addNewTodo(): void {
    this.showForm.set(true);
  }

  protected onCancelForm(): void {
    this.showForm.set(false);
  }

  protected onSubmitForm(data: Omit<ToDo, 'id'>) {
    this.todoService
      .saveTodo(data)
      .pipe(takeUntilDestroyed(this.destroyRef))
      .subscribe({
        complete: () => {
          if (!this.globalErrorService.error()) {
            this.showForm.set(false);
            this.updateData.next(true);
          }
        },
      });
  }

  protected onRemoveTodo(id: number) {
    this.todoService
      .removeTodo(id)
      .pipe(takeUntilDestroyed(this.destroyRef))
      .subscribe({
        complete: () => {
          alert('Removed');
          this.updateData.next(true);
        },
      });
  }

  protected onFinishTodo(isFinished: boolean, todo: ToDo): void {
    this.todoService
      .updateTodo({ ...todo, done: isFinished })
      .pipe(takeUntilDestroyed(this.destroyRef))
      .subscribe({
        complete: () => {
          if (!this.globalErrorService.error()) {
            this.updateData.next(true);
          }
        },
      });
  }
}
