import { Component, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './login.html',
  styleUrl: './login.css',
})
export class Login {
  // Сигнал для видимості пароля
  showPassword = signal<boolean>(false);

  togglePassword() {
    this.showPassword.update(v => !v);
  }
}