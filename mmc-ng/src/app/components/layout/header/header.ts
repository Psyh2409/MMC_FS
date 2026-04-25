import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';

@Component({
  selector: 'app-header',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './header.html',
  // styleUrl: './header.css' // Можна закоментувати або видалити, якщо файл порожній
})
export class Header {
  // Тимчасово імітуємо стан (потім це буде йти з AuthService)
  isLoggedIn = false; 
  userName = 'Сергій';
}