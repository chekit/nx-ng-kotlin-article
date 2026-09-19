import { provideHttpClient, withInterceptors, withXhr } from '@angular/common/http';
import { ApplicationConfig, provideBrowserGlobalErrorListeners, provideZonelessChangeDetection } from '@angular/core';
import { provideRouter } from '@angular/router';
import { errorHandlerInterceptor, globalLoaderInterceptor } from '@nx-ng-kotlin/core';
import { appRoutes } from './app.routes';

export const appConfig: ApplicationConfig = {
  providers: [
    provideBrowserGlobalErrorListeners(),
    provideRouter(appRoutes),
    provideZonelessChangeDetection(),
    provideHttpClient(withXhr(), withInterceptors([globalLoaderInterceptor, errorHandlerInterceptor])),
  ],
};
