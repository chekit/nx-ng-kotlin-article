import { computed, Injectable, signal } from '@angular/core';

@Injectable({
  providedIn: 'root',
})
export class GlobalErrorService {
  private error$ = signal<{ type: number; message: string[] } | null>(null);

  error = computed(() => this.error$());

  setError(type: number, message: string[]): void {
    this.error$.set({ type, message });
  }

  resetError(): void {
    this.error$.set(null);
  }
}
