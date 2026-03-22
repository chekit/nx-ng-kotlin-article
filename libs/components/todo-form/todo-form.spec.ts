import { ComponentFixture, TestBed } from '@angular/core/testing';
import { TodoForm } from './todo-form';
import { TodoFormPage } from './todo-form.spec-page';

describe('TodoForm', () => {
  let fixture: ComponentFixture<TodoForm>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [TodoForm],
    }).compileComponents();
  });

  it('should disabled reset by default', async () => {
    fixture = TestBed.createComponent(TodoForm);

    const page = new TodoFormPage(fixture);

    await fixture.whenStable();

    const addTodoButtonHtml = page.resetBtn?.querySelector('button') as HTMLButtonElement;
    expect(addTodoButtonHtml.disabled).toBe(true);
  });

  it('should disabled save by default', async () => {
    fixture = TestBed.createComponent(TodoForm);

    const page = new TodoFormPage(fixture);

    await fixture.whenStable();

    const addTodoButtonHtml = page.saveBtn?.querySelector('button') as HTMLButtonElement;
    expect(addTodoButtonHtml.disabled).toBe(true);
  });

  it('should enable reset when touched', async () => {
    fixture = TestBed.createComponent(TodoForm);

    const page = new TodoFormPage(fixture);

    await fixture.whenStable();

    page.titleInput.value = 'Test';
    page.titleInput.dispatchEvent(new Event('input'));

    await fixture.detectChanges();

    const addTodoButtonHtml = page.resetBtn?.querySelector('button') as HTMLButtonElement;
    expect(addTodoButtonHtml.disabled).toBe(false);
  });

  it('should enable save when tocuhed', async () => {
    fixture = TestBed.createComponent(TodoForm);

    const page = new TodoFormPage(fixture);

    await fixture.whenStable();

    page.titleInput.value = 'Test';
    page.titleInput.dispatchEvent(new Event('input'));

    await fixture.detectChanges();

    const addTodoButtonHtml = page.saveBtn?.querySelector('button') as HTMLButtonElement;
    expect(addTodoButtonHtml.disabled).toBe(false);
  });
});
