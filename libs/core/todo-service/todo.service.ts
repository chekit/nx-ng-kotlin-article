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
    return this.http.post<ToDo>(this.dataSource, data).pipe(
      catchError(() => {
        console.log('TMP Post', data);

        return EMPTY;
      }),
    );
  }

  updateTodo(data: Partial<ToDo>): Observable<'success' | 'failure'> {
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
