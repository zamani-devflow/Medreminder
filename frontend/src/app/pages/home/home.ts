import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatCardModule } from '@angular/material/card'; // ✅ hinzufügen
import { MedikamentSpeicherService, Medikament } from '../../services/medikament-speicher';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [CommonModule, MatCardModule], // ✅ MatCardModule hier einfügen
  templateUrl: './home.html',
  styleUrls: ['./home.scss']
})
export class Home {
  medikamente: Medikament[] = [];

  constructor(private readonly speicher: MedikamentSpeicherService) {
    this.speicher.medikamente$.subscribe(liste => {
      this.medikamente = liste;
    });
  }

  get medikamentenVorhanden(): boolean {
    return this.medikamente.length > 0;
  }
}
