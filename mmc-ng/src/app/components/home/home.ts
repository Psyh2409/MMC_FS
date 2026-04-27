// mmc-ng/src/app/components/home/home.ts
import { Component, OnInit, inject, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute } from '@angular/router'; // Для відстеження рубрик
import { ArticleService, ArticleTeaser } from '../../core/services/article';

interface ArticleTeaserDto {
  id: string;
  title: string;
  description: string;
}

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './home.html',
  styleUrl: './home.css'
})
export class Home implements OnInit {
  private articleService = inject(ArticleService);
  private route = inject(ActivatedRoute); // Додаємо цей інжект

  teasers = signal<ArticleTeaserDto[]>([]);

  ngOnInit(): void {
    // Слухаємо зміну параметрів в URL (наприклад, коли клікнули в меню на категорію)
    this.route.params.subscribe(params => {
      const category = params['category'];
      if (category) {
        this.loadArticlesByCategory(category);
      } else {
        this.loadAllTeasers();
      }
    });
  }

  // Метод для завантаження ВСІХ статей (для головної)
  private loadAllTeasers(): void {
    this.articleService.getTeasers().subscribe({
      next: (data) => {
        this.teasers.set(data);
        console.log('Завантажено всі тизери');
      },
      error: (err) => console.error('Помилка завантаження тизерів', err)
    });
  }

  // Метод для завантаження статей конкретної РУБРИКИ
  private loadArticlesByCategory(category: string): void {
    this.articleService.getTeasersByCategory(category).subscribe({
      next: (data) => {
        this.teasers.set(data);
        console.log(`Завантажено статті для категорії: ${category}`);
      },
      error: (err) => console.error(`Помилка завантаження категорії ${category}`, err)
    });
  }
}