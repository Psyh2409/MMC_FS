import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

// Описуємо структуру об'єкта, який ми чекаємо від Java
export interface ArticleTeaser {
  id: string; // Наш UUID з бекенду прийде як рядок
  title: string;
  description: string;
}

@Injectable({
  providedIn: 'root'
})
export class ArticleService {
  private http = inject(HttpClient);
  // Адреса нашого майбутнього контролера в Spring Boot
  private apiUrl = 'http://localhost:8080/api/v1/articles/teasers';

  getTeasers(): Observable<ArticleTeaser[]> {
    return this.http.get<ArticleTeaser[]>(this.apiUrl);
  }
}