import { Component, inject } from '@angular/core';
import { RouterModule } from '@angular/router';
import { TodoItem } from '@nx-ng-kotlin/components';
import { TodoService } from '@nx-ng-kotlin/services';

@Component({
  imports: [RouterModule, TodoItem],
  selector: 'app-root',
  templateUrl: './app.html',
  styleUrl: './app.scss',
})
export class App {
  private todoServoce = inject(TodoService);
}
