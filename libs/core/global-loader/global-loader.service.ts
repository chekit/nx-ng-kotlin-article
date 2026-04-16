import { computed, Injectable, signal } from '@angular/core';
import { DEFAULT_LOADING_MESSAGE } from './models/constants';

@Injectable({
  providedIn: 'root',
})
export class GlobalLoaderService {
  private loading$ = signal<boolean>(true);
  private loadingMessage$ = signal<string>(DEFAULT_LOADING_MESSAGE);

  isLoading = computed(() => this.loading$());
  loadingMessage = computed(() => this.loadingMessage$());

  setLoadingState(message?: string): void {
    this.loadingMessage$.set(message ?? DEFAULT_LOADING_MESSAGE);
    this.loading$.set(true);
  }

  resetLoadingState(): void {
    this.loadingMessage$.set(DEFAULT_LOADING_MESSAGE);
    this.loading$.set(false);
  }
}
