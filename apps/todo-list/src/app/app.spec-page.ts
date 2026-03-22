import { By } from '@angular/platform-browser';
import { SpecPageBase } from '@nx-ng-kotlin/shared';
import { App } from './app';

export class AppPage extends SpecPageBase<App> {
  get emptyMessage() {
    return this.getByTestId('empty-message');
  }

  get todosList() {
    return this.getByTestId('todo-list');
  }

  get addTodoButton() {
    return this.getByTestId('add-todo-btn');
  }

  get addTodoButtonDe() {
    return this.getDe('add-todo-btn');
  }

  get todoForm() {
    return this.getByTestId('todo-form');
  }

  get todoFormDe() {
    return this.getDe('todo-form');
  }

  get Todos() {
    return Array.from(this.getAllByTestId('todo-item'));
  }

  get TodoDes() {
    return this.fixture.debugElement.queryAll(By.css(this.getTestIdSelector('todo-item')));
  }
}
