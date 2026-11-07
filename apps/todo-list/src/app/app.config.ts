import { provideHttpClient, withInterceptors, withXhr } from '@angular/common/http';
import { ApplicationConfig, provideBrowserGlobalErrorListeners, provideZonelessChangeDetection } from '@angular/core';
import { provideRouter } from '@angular/router';
import {
  DataSource,
  dataSourceInterceptor,
  DataSourceUri,
  errorHandlerInterceptor,
  globalLoaderInterceptor
} from '@nx-ng-kotlin/core';
import { appRoutes } from './app.routes';
import { environment } from './environments/environment';

export const appConfig: ApplicationConfig = {
  providers: [
    provideBrowserGlobalErrorListeners(),
    provideRouter(appRoutes),
    provideZonelessChangeDetection(),
    provideHttpClient(withXhr(), withInterceptors([dataSourceInterceptor, globalLoaderInterceptor, errorHandlerInterceptor])),
    {
      provide: DataSource,
      useFactory: () => {
        return environment.isLocal ? `/data.json` : '/todos';
      }
    },
    {
      provide: DataSourceUri,
      useValue: environment.apiUrl
    }

  ],
};
