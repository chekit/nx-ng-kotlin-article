import { ChangeDetectionStrategy, Component, input, output } from '@angular/core';

@Component({
  selector: 'cmp-todo-item',
  templateUrl: './todo-item.html',
  styleUrl: './todo-item.scss',
  changeDetection: ChangeDetectionStrategy.OnPush,
})
export class TodoItem {
  data = input.required<any>();
  todoId = input(0);

  removeTodo = output();
}
