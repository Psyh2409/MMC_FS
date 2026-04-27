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
  private apiUrl = 'http://localhost:8080/api/v1/articles';

  // Додай до існуючого сервісу
  getTeaser(id: string): Observable<ArticleTeaser> {
    return this.http.get<ArticleTeaser>(`${this.apiUrl}/${id}/teaser`);
  }

  getTeasersByCategory(category: string): Observable<ArticleTeaser[]> {
    return this.http.get<ArticleTeaser[]>(`${this.apiUrl}/category/${category}/teasers`);
  }

  getArticle(id: string): Observable<ArticleFull> {
    return this.http.get<ArticleFull>(`${this.apiUrl}/${id}`, { withCredentials: true });
}

  getCategories(): Observable<Record<string, string>> {
    return this.http.get<Record<string, string>>(
      `${this.apiUrl}/categories`, 
      { withCredentials: true } // <--- Додати це
    );
  }

  getTeasers(): Observable<ArticleTeaser[]> {
    return this.http.get<ArticleTeaser[]>(
      `${this.apiUrl}/teasers`, 
      { withCredentials: true } // <--- І це
    );
  }

}

export interface CommentResponse {
  id: string;
  content: string;
  authorName: string;
  createdAt: string;
  replies: CommentResponse[];
}

export interface ArticleFull {
  id: string;
  title: string;
  content: string;
  authorName: string;
  createdAt: string;
  thumbnailUrl: string;
  comments: CommentResponse[];
}

