import { Component, output, signal } from '@angular/core';
import { form, FormField, required, submit } from '@angular/forms/signals';

@Component({
  selector: 'cmp-todo-form',
  templateUrl: './todo-form.html',
  styleUrl: './todo-form.scss',
  imports: [FormField],
})
export class TodoForm {
  cancelForm = output();

  private model = signal({ title: '', description: '' });
  protected form = form(this.model, ({ title }) => {
    required(title);
  });

  protected onSubmit(e: Event): void {
    e.preventDefault();

    submit(this.form, async () => {
      const result = this.model();

      console.log('Sending', result);
    });
  }

  protected onCancel(e: Event): void {
    e.preventDefault();

    this.cancelForm.emit();
  }
}
