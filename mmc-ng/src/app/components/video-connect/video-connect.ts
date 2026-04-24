import { Component, signal } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-video-connect',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './video-connect.html',
  styleUrls: ['./video-connect.css']
})
export class VideoConnectComponent {
  
  // 1. Повідомлення (підтримуємо обидві назви, щоб нічого не падало)
  public statusMessage = signal<string>('Система готова');
  public serverMessage = signal<string>('Сервер активний');

  // 2. Стани
  public sessionState = signal<string>('idle');

  // 3. МЕТОДИ (Кнопки)
  
  // Для (click)="startSession()"
  startSession() {
    this.statusMessage.set('Сесія стартує...');
    this.serverMessage.set('Встановлення зв’язку...');
  }

  // Для (click)="stopSession()"
  stopSession() {
    this.statusMessage.set('Зупинено');
    this.serverMessage.set('Сесію призупинено');
  }

  // Для (click)="endSession()"
  endSession() {
    this.statusMessage.set('Завершено');
    this.serverMessage.set('Сесію закрито');
  }

  // Для (click)="checkStatus()" - те, що вилетіло в помилці
  checkStatus() {
    this.statusMessage.set('Перевірка...');
    setTimeout(() => this.statusMessage.set('Все ок'), 1000);
  }
}