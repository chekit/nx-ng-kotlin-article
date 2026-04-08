import { computed, Injectable, signal } from '@angular/core';
import { GlobalError } from './models/global-error';

@Injectable({
  providedIn: 'root',
})
export class GlobalErrorService {
  private error$ = signal<GlobalError | null>(null);

  error = computed(() => this.error$());

  setError(type: number, message: string[]): void {
    this.error$.set({ type, message });
  }

  resetError(): void {
    this.error$.set(null);
  }
}
