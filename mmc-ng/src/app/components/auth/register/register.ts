import { Component, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';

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

  constructor(private http: HttpClient) {} // Впроваджуємо "телефон" для запитів

  // Дві незалежні функції
  togglePassword() { this.showPassword.update(v => !v); }
  toggleConfirmPassword() { this.showConfirmPassword.update(v => !v); }

  onSubmit() {
    if (this.password !== this.confirmPassword) {
      alert('Паролі не співпадають!');
      return;
    }
    // 2. Формуємо об'єкт для Java (назви полів мають збігатися з RegisterRequestDto)
    const signupData = {
      name: this.name,
      email: this.email,
      password: this.password
    };

    console.log('Відправка даних на сервер:', signupData);

   // 3. Робимо "постріл" на бекенд
this.http.post('http://localhost:8080/api/auth/register', signupData)
  .subscribe({
    next: (response) => {
      console.log('Java відповіла успіхом:', response);
      // Замінили текст на правдивий:
      alert('Ви успішно зареєстровані! На вашу пошту відправлено лист. Будь ласка, підтвердіть Email, щоб отримати можливість увійти.');
    },
    error: (err) => {
      console.error('Помилка зв’язку з сервером:', err);
      
      if (err.status === 0) {
        alert('Сервер Java не відповідає. Перевір, чи запущений проект в IDEA та чи працює генератор.');
      } else {
        // Тут теж можна бути точнішим, раз ми вже бачимо помилки 403
        alert('Помилка реєстрації. Можливо, такий email вже існує або доступ обмежений (403).');
      }
    }
  });
  }
}