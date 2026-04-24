import { Component, signal } from '@angular/core';
import { VideoConnectComponent } from './components/video-connect/video-connect';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [VideoConnectComponent],
  templateUrl: './app.html'
})
export class App {
  title = signal('MMC Platform');

  // 1. Створюємо сигнал для теми (стартуємо з "затишку")
  currentTheme = signal('brown');

  // 2. Масив усіх твоїх тем по порядку
  themes = [
    'brown', 'red', 'red-orange', 'orange', 'amber', 'yellow', 'lime',
    'green', 'teal', 'light-blue', 'blue', 'indigo', 'purple', 'pink', 'gray'
  ];

  // 3. Функція, яка змінює тему при кліку
  setTheme(themeName: string) {
    this.currentTheme.set(themeName);
  }
}