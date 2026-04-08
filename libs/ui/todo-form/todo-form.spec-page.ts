import { SpecPageBase } from '@nx-ng-kotlin/shared';
import { TodoForm } from './todo-form';

export class TodoFormPage extends SpecPageBase<TodoForm> {
  get resetBtn() {
    return this.getByTestId('reset-btn');
  }

  get cancelBtn() {
    return this.getByTestId('cancel-btn');
  }

  get saveBtn() {
    return this.getByTestId('save-btn');
  }

  get titleInput() {
    return this.getByTestId('title-input') as HTMLInputElement;
  }
}
