import { Component, OnInit, signal, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterModule, ActivatedRoute, Router } from '@angular/router'; // Додали Router
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule], // Прибрали HttpClientModule звідси
  templateUrl: './login.html',
  styleUrl: './login.css'
})
export class Login implements OnInit {
  // Послуги (Injects)
  private http = inject(HttpClient);
  private route = inject(ActivatedRoute);
  private router = inject(Router); // Наш навігатор

  // Сигнали та дані
  showPassword = signal<boolean>(false);
  emailValue = '';
  passwordValue = '';
  isVerified = false;
  errorMessage = '';

  ngOnInit() {
    this.route.queryParams.subscribe(params => {
      this.isVerified = params['verified'] === 'true';
    });
  }

  togglePassword() {
    this.showPassword.update(v => !v);
  }

  onLogin() {
    this.isVerified = false;
    this.errorMessage = ''; // Очищуємо помилку перед спробою

    const loginData = {
      email: this.emailValue,
      password: this.passwordValue
    };

    this.http.post('http://localhost:8080/api/auth/login', loginData, { withCredentials: true })
      .subscribe({
        next: (res: any) => {
          console.log('Login success');
          // Замість м'якого router.navigate робимо жорсткий перехід
          // Це змусить увесь сайт (і хедер, і теми) завантажитись з нуля з новими куками
          window.location.href = '/'; 
        },
        error: (err) => {
          this.errorMessage = 'Помилка авторизації. Перевірте дані.';
          console.error('Login error:', err);
        }
      });
  }
}