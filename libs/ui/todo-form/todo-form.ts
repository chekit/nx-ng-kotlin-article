import { Component, output, signal } from '@angular/core';
import { form, FormField, FormRoot, required } from '@angular/forms/signals';
import { api } from '@nx-ng-kotlin/core';
import { Button } from '../button/button';

const DEFAULT_STATE = { title: '', description: '', done: false } satisfies api.CreateTodoDto;

@Component({
  selector: 'cmp-todo-form',
  templateUrl: './todo-form.html',
  styleUrl: './todo-form.scss',
  imports: [FormField, FormRoot, Button],
})
export class TodoForm {
  cancelForm = output();
  submitForm = output<api.CreateTodoDto>();

  private model = signal(DEFAULT_STATE);
  protected todoForm = form(
    this.model,
    ({ title }) => {
      required(title, {
        message: 'This field should be filled in',
      });
    },
    {
      submission: {
        action: async () => this.onSubmit(),
      },
    },
  );

  protected onSubmit(): void {
    this.submitForm.emit(this.model());
  }

  protected onCancel(): void {
    this.cancelForm.emit();
  }
}
