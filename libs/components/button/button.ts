import { ChangeDetectionStrategy, Component, input, output } from '@angular/core';

@Component({
  selector: 'cmp-button',
  templateUrl: './button.html',
  styleUrl: './button.scss',
  changeDetection: ChangeDetectionStrategy.OnPush,
})
export class Button {
  btnTitle = input('');
  type = input<'button' | 'submit' | 'reset'>('button');
  disabled = input(false);

  btnClick = output();
}
