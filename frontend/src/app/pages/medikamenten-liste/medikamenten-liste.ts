import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatCardModule } from '@angular/material/card';
import { MatIconModule } from '@angular/material/icon';
import { MatButtonModule } from '@angular/material/button';
import { MedikamentSpeicherService, Medikament } from '../../services/medikament-speicher';

@Component({
  selector: 'app-medikamenten-liste',
  standalone: true,
  imports: [CommonModule, MatCardModule, MatIconModule, MatButtonModule],
  templateUrl: './medikamenten-liste.html',
  styleUrls: ['./medikamenten-liste.scss']
})
export class MedikamentenListeComponent {
  medikamente: Medikament[] = [];

  constructor(private readonly speicher: MedikamentSpeicherService) {
    this.speicher.medikamente$.subscribe(liste => {
      this.medikamente = liste;
    });
  }

  entfernen(index: number): void {
    this.speicher.entfernen(index);
  }

  leeren(): void {
    this.speicher.leeren();
  }
}
