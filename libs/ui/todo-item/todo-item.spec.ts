import { DebugElement } from '@angular/core';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { By } from '@angular/platform-browser';
import { TodoItem } from './todo-item';

describe('TodoItem', () => {
  let fixture: ComponentFixture<TodoItem>;
  let de: DebugElement;

  const TEST_TODO = {
    id: 42,
    title: 'Answer the question',
    description: 'The question of everything',
    done: false,
  };

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [TodoItem],
    }).compileComponents();

    fixture = TestBed.createComponent(TodoItem);
    fixture.componentRef.setInput('data', TEST_TODO);

    await fixture.whenStable();

    de = fixture.debugElement;
  });

  it('should show description', () => {
    fixture.detectChanges();

    const todoDescription = de.query(By.css('[data-testid="todo-description"]'));

    expect(todoDescription.nativeElement).toBeTruthy();
    expect(todoDescription.nativeElement.textContent).toBe(TEST_TODO.description);
  });

  it("shouldn't show description", () => {
    fixture.componentRef.setInput('data', { ...TEST_TODO, description: '' });

    fixture.detectChanges();

    const todoDescription = de.query(By.css('[data-testid="todo-description"]'));

    expect(todoDescription).toBeFalsy();
  });
});
