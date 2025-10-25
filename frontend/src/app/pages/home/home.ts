import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatCardModule } from '@angular/material/card';
import { MatIconModule } from '@angular/material/icon';
import { MatButtonModule } from '@angular/material/button';
import { MedikamentSpeicherService, Medikament } from '../../services/medikament-speicher';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [CommonModule, MatCardModule, MatIconModule, MatButtonModule],
  templateUrl: './home.html',
  styleUrls: ['./home.scss']
})
export class Home implements OnInit {
  medikamente: Medikament[] = [];
  aktuelleUhrzeit: string = '';

  constructor(private readonly speicher: MedikamentSpeicherService) {}

  ngOnInit(): void {
    // Uhrzeit aktualisieren
    setInterval(() => {
      this.aktuelleUhrzeit = new Date().toLocaleTimeString([], {
        hour: '2-digit',
        minute: '2-digit',
        second: '2-digit'
      });
    }, 1000);

    // Medikamente laden
    this.speicher.medikamente$.subscribe(liste => {
      this.medikamente = liste;
    });
  }

  get medikamentenVorhanden(): boolean {
    return this.medikamente.length > 0;
  }
}
