import { Component, OnInit, inject, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ArticleService, ArticleTeaser } from '../../core/services/article';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './home.html'
})
export class Home implements OnInit {
  private articleService = inject(ArticleService);
  
  // Використовуємо сигнали Angular 21 для реактивності
  teasers = signal<ArticleTeaser[]>([]);
  errorMessage = signal<string | null>(null);

  ngOnInit(): void {
    // Викликаємо наш Java-бекенд
    this.articleService.getTeasers().subscribe({
      next: (data) => {
        this.teasers.set(data);
      },
      error: (err) => {
        console.error('Помилка завантаження:', err);
        this.errorMessage.set('Не вдалося підключитися до сервера. Перевірте, чи запущений Spring Boot.');
      }
    });
  }
}