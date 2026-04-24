import { Routes } from '@angular/router';
import { VideoConnectComponent } from './components/video-connect/video-connect';
import { SessionLogComponent } from './components/session-log/session-log';

export const routes: Routes = [
  // Коли заходимо на головну - показуємо відео-зв'язок
  { path: '', component: VideoConnectComponent },
  
  // Коли заходимо на /sessions - показуємо журнал
  { path: 'sessions', component: SessionLogComponent },
  
  // Якщо ввели якусь фігню - повертаємо на головну
  { path: '**', redirectTo: '' }
];