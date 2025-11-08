import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MedikamentSpeicherService, Medikament } from '../../services/medikament-speicher';
import { ProtokollService } from '../../services/protokoll.service';
import { MatIconModule } from '@angular/material/icon';
import { MatCardModule } from '@angular/material/card';
import { MatButtonModule } from '@angular/material/button';

@Component({
  selector: 'app-einnahme-protokoll',
  standalone: true,
  imports: [
    CommonModule,
    MatIconModule,
    MatCardModule,
    MatButtonModule
  ],
  templateUrl: './einnahme-protokoll.html',
  styleUrls: ['./einnahme-protokoll.scss']
})
export class EinnahmeProtokollComponent {
  medikamente: Medikament[] = [];

  constructor(
    private readonly speicher: MedikamentSpeicherService,
    private readonly protokollService: ProtokollService
  ) {
    this.speicher.medikamente$.subscribe(liste => {
      this.medikamente = liste;
    });
  }

  downloadCsv(): void {
    this.protokollService.exportProtokollCsv().subscribe(blob => {
      const url = window.URL.createObjectURL(blob);
      const a = document.createElement('a');
      a.href = url;
      a.download = 'protokoll_export.csv';
      a.click();
      window.URL.revokeObjectURL(url);
    });
  }
}
