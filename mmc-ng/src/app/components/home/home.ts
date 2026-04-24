import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './home.html',
  styleUrl: './home.css'
})
export class HomeComponent {
  // Наші тимчасові дані
  teasers = [
    { id: 1, title: 'Тривога та її сенс', description: 'Як зрозуміти механізми тривоги...' },
    { id: 2, title: 'Криза близькості', description: 'Чому ми іноді боїмося тих, кого любимо...' },
    { id: 3, title: 'Відновлення ресурсу', description: 'Практичні кроки для повернення енергії...' }
  ];
}