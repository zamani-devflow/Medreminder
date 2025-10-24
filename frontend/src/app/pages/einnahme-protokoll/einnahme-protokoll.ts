import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MedikamentSpeicherService, Medikament } from '../../services/medikament-speicher';

@Component({
  selector: 'app-einnahme-protokoll',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './einnahme-protokoll.html',
  styleUrls: ['./einnahme-protokoll.scss']
})
export class EinnahmeProtokollComponent {
  medikamente: Medikament[] = [];

  constructor(private readonly speicher: MedikamentSpeicherService) {
    this.speicher.medikamente$.subscribe(liste => {
      this.medikamente = liste;
    });
  }
}
