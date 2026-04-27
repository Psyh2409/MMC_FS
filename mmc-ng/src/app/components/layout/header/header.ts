import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { HttpClient } from '@angular/common/http'; // ДОДАЙ ЦЕ
import { ArticleService } from '../../../core/services/article';

@Component({
  selector: 'app-header',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './header.html'
})
export class Header implements OnInit {
  private articleService = inject(ArticleService);
  private http = inject(HttpClient); // ДОДАЙ ЦЕ
  
  categories: Record<string, string> = {};
  isLoggedIn = false; 
  userName = ''; // Порожньо за замовчуванням

  // src/app/components/layout/header/header.ts

ngOnInit(): void {
  // 1. Рубрикатор
  this.articleService.getCategories().subscribe({
    next: (data) => this.categories = data,
    error: (err) => console.error('Помилка рубрик:', err)
  });

  // 2. Хто я? (Обов'язково з withCredentials!)
  this.http.get<{name: string}>('http://localhost:8080/api/auth/me', { withCredentials: true })
    .subscribe({
      next: (user) => {
        this.isLoggedIn = true;
        this.userName = user.name;
      },
      error: () => this.isLoggedIn = false
    });
}

logout(): void {
  this.http.post('http://localhost:8080/api/auth/logout', {}, { withCredentials: true })
    .subscribe(() => {
      this.isLoggedIn = false;
      this.userName = '';
      window.location.href = '/'; // Жорстке скидання на головну
    });
}
}