import { Component, OnInit, ViewChild } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatCardModule } from '@angular/material/card';
import { MatIconModule } from '@angular/material/icon';
import { MatButtonModule } from '@angular/material/button';
import { MedikamentSpeicherService, Medikament } from '../../services/medikament-speicher';
import { AlarmOverlayComponent } from '../../components/alarm-overlay/alarm-overlay';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [
    CommonModule,
    MatCardModule,
    MatIconModule,
    MatButtonModule,
    AlarmOverlayComponent
  ],
  templateUrl: './home.html',
  styleUrls: ['./home.scss']
})
export class Home implements OnInit {
  medikamente: Medikament[] = [];
  aktuelleUhrzeit: string = '';
  nachricht = ''; // 💬 Nachricht nach Alarm-Stopp oder Systemstart

  @ViewChild(AlarmOverlayComponent) overlay?: AlarmOverlayComponent;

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

  // 🔔 Wird aufgerufen, wenn Overlay gestoppt wird
  onOverlayStopped(): void {
    this.nachricht = '🛑 Alarm wurde gestoppt. 💬 Bitte nehmen Sie Ihr Medikament in Ruhe.';
    setTimeout(() => {
      this.nachricht = '';
    }, 10000); // Nachricht verschwindet nach 10 Sekunden
  }

  // 📢 Wird aufgerufen, wenn Erinnerungssystem gestartet wird
  startErinnerung(): void {
    console.log('🔔 Erinnerungssystem wurde gestartet');
    this.nachricht = '📢 Das Erinnerungssystem ist jetzt aktiv. Sie werden zuverlässig erinnert.';
    setTimeout(() => {
      this.nachricht = '';
    }, 8000); // Nachricht verschwindet nach 8 Sekunden
  }

  // 🚨 Testalarm auslösen
  testAlarm(): void {
    const audioUrl = 'assets/audio/alarm.mp3'; // Pfad zu deiner Alarm-Tondatei
    this.overlay?.open(audioUrl, '🔔 Testalarm: Bitte nehmen Sie Ihr Medikament.');
  }
}
