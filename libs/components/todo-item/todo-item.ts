import { ChangeDetectionStrategy, Component } from '@angular/core';

@Component({
  selector: 'cmp-todo-item',
  imports: [],
  templateUrl: './todo-item.html',
  styleUrl: './todo-item.scss',
  changeDetection: ChangeDetectionStrategy.OnPush,
})
export class TodoItem {}
