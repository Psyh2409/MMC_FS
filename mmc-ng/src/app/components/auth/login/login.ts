import { Component, OnInit, signal } from '@angular/core'; // Додали signal
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterModule, ActivatedRoute } from '@angular/router';
import { HttpClient, HttpClientModule } from '@angular/common/http';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule, HttpClientModule],
  templateUrl: './login.html',
  styleUrl: './login.css'
})
export class Login implements OnInit {
  // 1. Додаємо сигнал для ока (по замовчуванню пароль приховано)
  showPassword = signal<boolean>(false);
  
  emailValue = '';
  passwordValue = '';
  isVerified = false;
  errorMessage = '';

  constructor(
    private http: HttpClient,
    private route: ActivatedRoute
  ) {}

  ngOnInit() {
    this.route.queryParams.subscribe(params => {
      this.isVerified = params['verified'] === 'true';
    });
  }

  // 2. Додаємо функцію перемикання (ту, яку шукає HTML)
  togglePassword() {
    this.showPassword.update(v => !v);
  }

  onLogin() {
    this.isVerified = false;
    const loginData = {
      email: this.emailValue,
      password: this.passwordValue
    };

    this.http.post('http://localhost:8080/api/auth/login', loginData, { withCredentials: true })
  .subscribe({
    next: (res: any) => {
      console.log('Login success');
      alert('Вхід успішний! Сесія створена.');
      // Тут можна додати перехід на головну: this.router.navigate(['/']);
    },
    error: (err) => {
      this.errorMessage = 'Помилка авторизації. Перевірте дані.';
      console.error('Login error:', err);
    }
  });
  }
}