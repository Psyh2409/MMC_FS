import { Routes } from '@angular/router';
import { Home } from './components/home/home';
import { SessionLog } from './components/session-log/session-log';
import { Login } from './components/auth/login/login';
import { Register } from './components/auth/register/register';
// Імпортуйте компонент відеоконекту, якщо він вже створений (наприклад, VideoConnectComponent)

export const routes: Routes = [
  { path: '', component: Home },                         // Головна (Вітрина)
  { path: 'sessions', component: SessionLog },   // Журнал сесій
  { path: 'login', component: Login },           // Вхід
  { path: 'register', component: Register },
  // app.routes.ts
{ path: 'issues/:category', component: Home }, // Або спеціальний компонент для списку     // Реєстрація
  // { path: 'video', component: VideoConnectComponent }, // Відеоміст (активуємо, коли перевіримо назву)
  { path: '**', redirectTo: '' }                         // Захист від помилок
];