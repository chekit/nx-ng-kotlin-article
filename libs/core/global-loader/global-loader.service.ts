import { computed, Injectable, signal } from '@angular/core';

@Injectable({
  providedIn: 'root',
})
export class GlobalLoaderService {
  private loading$ = signal<boolean>(true);

  isLoading = computed(() => this.loading$());

  setLoadingState(): void {
    this.loading$.set(true);
  }

  resetLoadingState(): void {
    this.loading$.set(false);
  }
}
