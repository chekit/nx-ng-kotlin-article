import { HttpEvent, HttpHandlerFn, HttpRequest } from '@angular/common/http';
import { inject } from '@angular/core';
import { finalize, Observable, tap } from 'rxjs';
import { GlobalLoaderService } from './global-loader.service';

export function globalLoaderInterceptor(
  req: HttpRequest<unknown>,
  next: HttpHandlerFn,
): Observable<HttpEvent<unknown>> {
  const globalLoaderService = inject(GlobalLoaderService);

  return next(req).pipe(
    tap(() =>
      req.method !== 'GET' ? globalLoaderService.setLoadingState('Updating...') : globalLoaderService.setLoadingState(),
    ),
    finalize(() => globalLoaderService.resetLoadingState()),
  );
}
