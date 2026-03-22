import { TestBed } from '@angular/core/testing';
import { TodoService } from '@nx-ng-kotlin/services';
import { of } from 'rxjs';
import { App } from './app';
import { AppPage } from './app.spec-page';

describe('App', () => {
  const todoServiceStub = {
    getTodos: vi.fn(),
    saveTodo: vi.fn().mockReturnValue(of({})),
    removeTodo: vi.fn().mockReturnValue(of('')),
  };

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [App],
      providers: [
        {
          provide: TodoService,
          useValue: todoServiceStub,
        },
      ],
    }).compileComponents();
  });

  it('should show empty message', async () => {
    todoServiceStub.getTodos.mockReturnValue(of([]));
    const fixture = TestBed.createComponent(App);
    const page = new AppPage(fixture);

    await fixture.whenStable();

    expect(page.emptyMessage).toBeTruthy();
  });

  it('should show todos list', async () => {
    todoServiceStub.getTodos.mockReturnValue(of([{}]));
    const fixture = TestBed.createComponent(App);
    const page = new AppPage(fixture);

    await fixture.whenStable();

    expect(page.todosList).toBeTruthy();
  });

  it('should show todo form', async () => {
    todoServiceStub.getTodos.mockReturnValue(of([{}]));
    const fixture = TestBed.createComponent(App);
    const page = new AppPage(fixture);

    await fixture.whenStable();

    page.addTodoButtonDe.triggerEventHandler('btnClick');

    await fixture.detectChanges();

    expect(page.todoForm).toBeTruthy();
  });

  it('should close todo form', async () => {
    todoServiceStub.getTodos.mockReturnValue(of([{}]));
    const fixture = TestBed.createComponent(App);
    const page = new AppPage(fixture);

    await fixture.whenStable();

    page.addTodoButtonDe.triggerEventHandler('btnClick');

    await fixture.detectChanges();

    expect(page.todoForm).toBeTruthy();

    page.todoFormDe.triggerEventHandler('cancelForm');

    await fixture.detectChanges();

    expect(page.todoForm).toBeFalsy();
  });

  it('should save todo', async () => {
    todoServiceStub.getTodos.mockReturnValue(of([{}]));
    const fixture = TestBed.createComponent(App);
    const page = new AppPage(fixture);

    await fixture.whenStable();

    page.addTodoButtonDe.triggerEventHandler('btnClick');

    await fixture.detectChanges();

    expect(page.todoForm).toBeTruthy();

    page.todoFormDe.triggerEventHandler('submitForm');

    await fixture.detectChanges();

    expect(todoServiceStub.saveTodo).toHaveBeenCalled();
  });

  it('should disable add todo button', async () => {
    todoServiceStub.getTodos.mockReturnValue(of([{}]));
    const fixture = TestBed.createComponent(App);
    const page = new AppPage(fixture);

    await fixture.whenStable();

    page.addTodoButtonDe.triggerEventHandler('btnClick');

    await fixture.detectChanges();

    expect(page.todoForm).toBeTruthy();

    const addTodoButtonHtml = page.addTodoButton?.querySelector('button') as HTMLButtonElement;
    expect(addTodoButtonHtml.disabled).toBe(true);
  });

  it('should remove todo', async () => {
    todoServiceStub.getTodos.mockReturnValue(of([{ id: 0, title: 'Test todo', descritpino: '', done: true }]));
    const fixture = TestBed.createComponent(App);
    const page = new AppPage(fixture);

    await fixture.whenStable();

    expect(page.todosList).toBeTruthy();

    const [todo] = page.TodoDes;

    todo.triggerEventHandler('removeTodo');

    expect(todoServiceStub.removeTodo).toHaveBeenCalledWith(0);
  });
});
