import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { catchError, EMPTY, map, Observable } from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class TodoService {
  private http = inject(HttpClient);

  getTodos(): Observable<any> {
    return this.http.get('data.json', {
      responseType: 'json',
    });
  }

  saveTodo(data: any): Observable<any> {
    return this.http.post('/', { body: data }).pipe(
      map(() => {
        console.log(data);
      }),
      catchError(() => {
        console.log('TMP', data);

        return EMPTY;
      }),
    );
  }
}
