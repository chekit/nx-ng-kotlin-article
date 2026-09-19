import { HttpEvent, HttpHandlerFn, HttpRequest } from '@angular/common/http';
import { inject } from '@angular/core';
import {finalize, map, Observable, tap} from 'rxjs';
import {DataSourceUri, GlobalLoaderService} from "@nx-ng-kotlin/core";

export function dataSourceInterceptor(
  req: HttpRequest<unknown>,
  next: HttpHandlerFn,
): Observable<HttpEvent<unknown>> {
  const dataSourceUri = inject(DataSourceUri);

  const newReq = req.clone({
    url: `${dataSourceUri}${req.url}`,
  });

  return next(newReq);
}
