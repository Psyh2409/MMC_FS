import { Component, inject, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-session-log',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './session-log.html',
  styleUrls: ['./session-log.css']
})
export class SessionLogComponent implements OnInit {
  private http = inject(HttpClient);

  // Створюємо саме той об'єкт, який шукає твій HTML
  public sessionService = {
    sessions: signal<any[]>([])
  };

  ngOnInit(): void {
    // Прямий запит до Java
    this.http.get<any[]>('http://localhost:8080/api/v1/sessions').subscribe({
      next: (data) => {
        this.sessionService.sessions.set(data);
      },
      error: (err) => console.error("Java Error:", err)
    });
  }
}