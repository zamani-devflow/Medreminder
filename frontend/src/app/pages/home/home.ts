import { Component } from '@angular/core';
import { CommonModule } from '@angular/common'; // ← hinzufügen

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [CommonModule], // ← hinzufügen
  templateUrl: './home.html',
  styleUrl: './home.scss'
})
export class Home {
  medikamentenVorhanden = false;
}
