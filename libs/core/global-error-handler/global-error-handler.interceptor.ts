import { HttpEvent, HttpHandlerFn, HttpRequest } from '@angular/common/http';
import { inject } from '@angular/core';
import { catchError, EMPTY, Observable } from 'rxjs';
import { GlobalErrorService } from './global-error-handler.service';

export function errorHandlerInterceptor(
  req: HttpRequest<unknown>,
  next: HttpHandlerFn,
): Observable<HttpEvent<unknown>> {
  const globalErrorService = inject(GlobalErrorService);

  return next(req).pipe(
    catchError((err) => {
      globalErrorService.setError(err.status, [`Something bad happend:`, err.message]);

      return EMPTY;
    }),
  );
}
