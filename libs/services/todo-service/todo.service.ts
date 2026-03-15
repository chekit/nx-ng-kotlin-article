import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { catchError, EMPTY, map, Observable } from 'rxjs';
import { ToDo } from './todo.model';

@Injectable({
  providedIn: 'root',
})
export class TodoService {
  private http = inject(HttpClient);

  getTodos(): Observable<ToDo[]> {
    return this.http.get<ToDo[]>('data.json', {
      responseType: 'json',
    });
  }

  saveTodo(data: ToDo): Observable<ToDo> {
    return this.http.post<ToDo>('/', { body: data }).pipe(
      map(() => {
        console.log(data);
        return data;
      }),
      catchError(() => {
        console.log('TMP Post', data);

        return EMPTY;
      }),
    );
  }

  removeTodo(id: number): Observable<any> {
    return this.http.delete(`/${id}`).pipe(
      catchError(() => {
        console.log('TMP Remove', id);

        return EMPTY;
      }),
    );
  }
}
