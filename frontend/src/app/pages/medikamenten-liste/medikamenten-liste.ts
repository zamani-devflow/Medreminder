import { Component } from '@angular/core';
import { MatCardModule } from '@angular/material/card';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-medikamenten-liste',
  standalone: true,
  imports: [MatCardModule,CommonModule],
  templateUrl: './medikamenten-liste.html',
  styleUrl: './medikamenten-liste.scss'
})
export class MedikamentenListe {
  medikamente = [
  { name: 'Aspirin', dosierung: '100mg', uhrzeit: '08:00' },
  { name: 'Metformin', dosierung: '500mg', uhrzeit: '12:00' },
  { name: 'Lisinopril', dosierung: '10mg', uhrzeit: '18:00' }
];


}
