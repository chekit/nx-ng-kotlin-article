import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { catchError, EMPTY, Observable } from 'rxjs';
import { DataSource } from '../data-source/data-source.token';
import { Todo, UpdateTodoDto } from '../models';

@Injectable({
  providedIn: 'root',
})
export class TodoService {
  private http = inject(HttpClient);
  private dataSource = inject(DataSource);

  getTodos(): Observable<Required<Todo>[]> {
    return this.http
      .get<Required<Todo>[]>(this.dataSource, {
        responseType: 'json',
      })
      .pipe(
        catchError(() => {
          console.log('TMP GET');

          return EMPTY;
        }),
      );
  }

  saveTodo(data: UpdateTodoDto): Observable<Todo> {
    return this.http.post<Todo>(this.dataSource, data).pipe(
      catchError(() => {
        console.log('TMP Post', data);

        return EMPTY;
      }),
    );
  }

  updateTodo(data: Partial<Todo>): Observable<'success' | 'failure'> {
    const { id, ...body } = data;
    return this.http.patch<'success' | 'failure'>(`${this.dataSource}/${id}`, body).pipe(
      catchError(() => {
        console.log('TMP Remove', data);

        return EMPTY;
      }),
    );
  }

  removeTodo(id: number): Observable<'success' | 'failure'> {
    return this.http.delete<'success' | 'failure'>(`${this.dataSource}/${id}`).pipe(
      catchError(() => {
        console.log('TMP Remove', id);

        return EMPTY;
      }),
    );
  }
}
