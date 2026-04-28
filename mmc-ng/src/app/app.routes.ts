import { Routes } from '@angular/router';
import { Home } from './components/home/home';
import { SessionLog } from './components/session-log/session-log';
import { Login } from './components/auth/login/login';
import { Register } from './components/auth/register/register';
import { authGuard } from './core/guards/auth.guard'; // Імпортуємо охоронця

export const routes: Routes = [
  { path: '', component: Home },
  { 
    path: 'sessions', 
    component: SessionLog, 
    canActivate: [authGuard],
    data: { roles: ['ADMIN', 'THERAPIST'] } // Сюди тільки еліта
  },
  { path: 'login', component: Login },
  { path: 'register', component: Register },
  { 
    path: 'article-editor', // Наприклад, сторінка створення статей
    component: Home, // Поки що затичка
    canActivate: [authGuard],
    data: { roles: ['ADMIN', 'THERAPIST'] } 
  },
  { path: '**', redirectTo: '' }
];