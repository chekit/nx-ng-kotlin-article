import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { catchError, EMPTY, Observable } from 'rxjs';
import { ToDo } from './todo.model';
import {DataSource} from "../data-source/data-source.token";

@Injectable({
  providedIn: 'root',
})
export class TodoService {
  private http = inject(HttpClient);
  private dataSource = inject(DataSource);

  getTodos(): Observable<ToDo[]> {
    return this.http
      .get<ToDo[]>(this.dataSource, {
        responseType: 'json',
      })
      .pipe(
        catchError(() => {
          console.log('TMP GET');

          return EMPTY;
        }),
      );
  }

  saveTodo(data: Omit<ToDo, 'id'>): Observable<ToDo> {
    return this.http.post<ToDo>('/', { body: data }).pipe(
      catchError(() => {
        console.log('TMP Post', data);

        return EMPTY;
      }),
    );
  }

  updateTodo(data: Partial<ToDo>): Observable<'success' | 'failure'> {
    return this.http.put<any>(`/`, { body: data }).pipe(
      catchError(() => {
        console.log('TMP Remove', data);

        return EMPTY;
      }),
    );
  }

  removeTodo(id: number): Observable<'success' | 'failure'> {
    return this.http.delete<'success' | 'failure'>(`/${id}`).pipe(
      catchError(() => {
        console.log('TMP Remove', id);

        return EMPTY;
      }),
    );
  }
}
