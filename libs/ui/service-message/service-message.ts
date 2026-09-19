import { Component, input } from '@angular/core';

@Component({
  selector: 'cmp-service-message',
  template: `
    <div
      class="service-message"
      [class.is-error]="type() === 'error'"
      [class.is-success]="type() === 'success'"
      [class.is-note]="type() === 'note'">
      <ng-content />
    </div>
  `,
  styles: `
    .service-message {
      padding: 20px;
      margin: 20px 0;
      border-radius: 6px;

      text-align: center;

      &.is-note {
        background-color: #bbe0ff;
        border: 1px solid #85acf4;
      }

      &.is-error {
        background-color: #ffbbbb;
        border: 1px solid #f48585;
      }

      &.is-success {
        background-color: #c1ffbb;
        border: 1px solid #93f268;
      }

      ::ng-deep p {
        margin: 0.3em;
        line-height: 1.3;
      }
    }
  `,
})
export class ServiceMessage {
  type = input.required<'error' | 'success' | 'note'>();
}
