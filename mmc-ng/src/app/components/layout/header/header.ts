import { Component, Input, Output, EventEmitter } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-header',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './header.html',
  styleUrls: ['./header.css']
})
export class Header {
  @Input() themes: string[] = [];
  @Input() currentTheme = 'classic';
  @Input() title = '';
  @Output() themeChange = new EventEmitter<string>();

  setTheme(theme: string) {
    this.themeChange.emit(theme);
  }
}