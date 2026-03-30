import { ComponentFixture } from '@angular/core/testing';
import { By } from '@angular/platform-browser';

export class SpecPageBase<T> {
  private compiled: HTMLElement;

  constructor(protected fixture: ComponentFixture<T>) {
    this.compiled = fixture.nativeElement;
  }

  protected getByTestId(id: string): HTMLElement | null {
    return this.compiled.querySelector(this.getTestIdSelector(id));
  }

  protected getAllByTestId(id: string): NodeListOf<HTMLElement> {
    return this.compiled.querySelectorAll(this.getTestIdSelector(id));
  }

  protected getDe(id: string) {
    return this.fixture.debugElement.query(By.css(this.getTestIdSelector(id)));
  }

  protected getTestIdSelector(id: string): string {
    return `[data-testid=${id}]`;
  }
}
