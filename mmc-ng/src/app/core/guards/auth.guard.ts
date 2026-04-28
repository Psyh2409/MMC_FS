import { inject } from '@angular/core';
import { Router, ActivatedRouteSnapshot } from '@angular/router';
import { HttpClient } from '@angular/common/http';
import { map, catchError, of } from 'rxjs';

export const authGuard = (route: ActivatedRouteSnapshot) => {
  const http = inject(HttpClient);
  const router = inject(Router);

  // Отримуємо ролі, які ми дозволили для цього маршруту в app.routes.ts
  const expectedRoles = route.data['roles'] as Array<string>;

  return http.get<{name: string, role: string}>('http://localhost:8080/api/auth/me', { withCredentials: true }).pipe(
    map(user => {
      // Якщо ролі не вказані — пускаємо будь-якого авторизованого
      if (!expectedRoles || expectedRoles.length === 0) return true;

      // Якщо роль користувача є в списку дозволених — ПАСШЕ!
      if (expectedRoles.includes(user.role)) {
        return true;
      } 

      // Якщо роль не підходить (наприклад, Reader лізе в Sessions) — копаємо на головну
      console.warn('Доступ заборонено: недостатньо прав');
      router.navigate(['/']);
      return false;
    }),
    catchError(() => {
      router.navigate(['/login']);
      return of(false);
    })
  );
};