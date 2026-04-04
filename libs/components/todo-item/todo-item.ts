import { ChangeDetectionStrategy, Component, input, output } from '@angular/core';
import { Button } from '../button/button';

@Component({
  selector: 'cmp-todo-item',
  templateUrl: './todo-item.html',
  styleUrl: './todo-item.scss',
  imports: [Button],
  changeDetection: ChangeDetectionStrategy.OnPush,
})
export class TodoItem {
  data = input.required<any>();
  todoId = input(0);

  finishTodo = output<boolean>();
  removeTodo = output();
}
