import { Component } from '@angular/core';

@Component({
  selector: 'cmp-loader',
  template: '<p>Loading...</p>',
  styles: `
    :host {
      position: fixed;
      top: 0;
      left: 0;
      z-index: 10;
      display: flex;
      align-items: center;
      justify-content: center;
      width: 100vw;
      height: 100vh;
      background-color: rgba(0, 0, 0, 0.45);
      color: white;
      font-size: 1.1em;
    }
  `,
})
export class LoaderComponent {}
