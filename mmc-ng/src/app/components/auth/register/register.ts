import { Component, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [CommonModule, RouterModule, FormsModule],
  templateUrl: './register.html',
  styleUrl: './register.css'
})
export class Register {
  // Тепер у нас два незалежних сигнали
  showPassword = signal<boolean>(false);
  showConfirmPassword = signal<boolean>(false);

  name = '';
  email = '';
  password = '';
  confirmPassword = '';

  // Дві незалежні функції
  togglePassword() { this.showPassword.update(v => !v); }
  toggleConfirmPassword() { this.showConfirmPassword.update(v => !v); }

  onSubmit() {
    if (this.password !== this.confirmPassword) {
      alert('Паролі не співпадають!');
      return;
    }
    console.log('Дані реєстрації:', { name: this.name, email: this.email });
  }
}