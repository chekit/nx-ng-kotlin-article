import { Component, DestroyRef, inject, output, signal } from '@angular/core';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { form, FormField, FormRoot, required } from '@angular/forms/signals';
import { TodoService } from '@nx-ng-kotlin/services';
import { Button } from '../button/button';

@Component({
  selector: 'cmp-todo-form',
  templateUrl: './todo-form.html',
  styleUrl: './todo-form.scss',
  imports: [FormField, FormRoot, Button],
})
export class TodoForm {
  cancelForm = output();

  private todoService = inject(TodoService);
  private destroyRef = inject(DestroyRef);

  private model = signal({ title: '', description: '' });
  protected form = form(
    this.model,
    ({ title }) => {
      required(title);
    },
    {
      submission: {
        action: async () => this.onSubmit(),
      },
    },
  );

  protected onSubmit(): void {
    const result = this.model();

    this.todoService
      .saveTodo(result)
      .pipe(takeUntilDestroyed(this.destroyRef))
      .subscribe({
        complete: () => {
          this.cancelForm.emit();
        },
      });
  }

  protected onCancel(): void {
    this.cancelForm.emit();
  }
}
