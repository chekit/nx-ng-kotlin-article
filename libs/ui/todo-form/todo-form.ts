import {ChangeDetectionStrategy, Component, output, signal} from '@angular/core';
import {form, FormField, FormRoot, required} from '@angular/forms/signals';
import {Button} from '../button/button';
import {CreateTodoDto} from "../../core/models";

@Component({
  selector: 'cmp-todo-form',
  templateUrl: './todo-form.html',
  styleUrl: './todo-form.scss',
  imports: [FormField, FormRoot, Button],
  changeDetection: ChangeDetectionStrategy.OnPush,
})
export class TodoForm {
  cancelForm = output();
  submitForm = output<CreateTodoDto>();

  private model = signal<CreateTodoDto>({ title: '', description: '', done: false });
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
