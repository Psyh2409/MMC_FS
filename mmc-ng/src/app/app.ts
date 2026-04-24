import { Component, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterOutlet } from '@angular/router';
import { Header } from './components/layout/header/header';
import { Footer } from './components/layout/footer/footer';

@Component({
  selector: 'app-root',
  standalone: true,
  // Додаємо ВСЕ, що використовуємо в HTML
  imports: [CommonModule, RouterOutlet, Header, Footer], 
  templateUrl: './app.html'
})
export class App {
  title = signal('MMC Platform');
  currentTheme = signal('brown');

  themes = [
    'brown', 'red', 'red-orange', 'orange', 'amber', 'yellow', 'lime',
    'green', 'teal', 'light-blue', 'blue', 'indigo', 'purple', 'pink', 'gray'
  ];

  setTheme(themeName: string) {
    this.currentTheme.set(themeName);
  }
}