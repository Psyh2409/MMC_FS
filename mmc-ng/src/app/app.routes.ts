import { Routes } from '@angular/router';
import { SessionLogComponent } from './components/session-log/session-log';
import { HomeComponent } from './components/home/home';

export const routes: Routes = [
  { path: '', component: HomeComponent }, // Тепер при старті відкривається Вітрина
  { path: 'sessions', component: SessionLogComponent }, // /sessions -> Журнал
  { path: '**', redirectTo: '' } // Захист від помилок
];