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
  // Тут згодом додамо перевірку стану авторизації (JWT / Google)
}