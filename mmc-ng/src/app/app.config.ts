import { ApplicationConfig, provideBrowserGlobalErrorListeners } from '@angular/core';
import { provideRouter } from '@angular/router';
import { provideHttpClient } from '@angular/common/http'; // 1. МИ ТІЛЬКИ ДОДАЛИ ЦЕ (для зв'язку з Java)

import { routes } from './app.routes';

export const appConfig: ApplicationConfig = {
  providers: [
    provideBrowserGlobalErrorListeners(), // 2. ЦЕ БУЛО У ТЕБЕ (захист від помилок) - ЗАЛИШАЄМО
    provideRouter(routes),                 // 3. ЦЕ БУЛО У ТЕБЕ (навігація) - ЗАЛИШАЄМО
    provideHttpClient()                    // 4. МИ ДОДАЛИ ЦЕ - БЕЗ ЦЬОГО НЕ БУДЕ ВІДЕОЗВ'ЯЗКУ
  ]
};