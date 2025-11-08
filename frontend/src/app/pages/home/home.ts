import { Component, OnInit, ViewChild } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatCardModule } from '@angular/material/card';
import { MatIconModule } from '@angular/material/icon';
import { MatButtonModule } from '@angular/material/button';
import { MedikamentSpeicherService, Medikament } from '../../services/medikament-speicher';
import { AlarmOverlayComponent } from '../../components/alarm-overlay/alarm-overlay';
import { ErinnerungsService } from '../../services/erinnerungs.service';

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
  nachricht = '';

  @ViewChild(AlarmOverlayComponent) overlay?: AlarmOverlayComponent;

  constructor(
    private readonly speicher: MedikamentSpeicherService,
    private readonly erinnerung: ErinnerungsService
  ) {}

  ngOnInit(): void {
    // ⏰ Uhrzeit anzeigen
    setInterval(() => {
      this.aktuelleUhrzeit = new Date().toLocaleTimeString([], {
        hour: '2-digit',
        minute: '2-digit',
        second: '2-digit'
      });

      // 🔔 Erinnerung prüfen
      const faellige = this.speicher.pruefeErinnerung();
      for (const med of faellige) {
        this.overlay?.open('/assets/audio/alarm.mp3', `🔔 ${med.name} jetzt einnehmen`);
      }
    }, 60000); // alle 60 Sekunden prüfen

    // 💊 Medikamente laden
    this.speicher.medikamente$.subscribe(liste => {
      this.medikamente = liste;
    });

    // 📢 Erinnerungssystem abonnieren (optional)
    this.erinnerung.alarm$.subscribe(alarm => {
      this.overlay?.open(alarm.audio, `🔔 Erinnerung: ${alarm.name} jetzt einnehmen`);
    });
  }

  get medikamentenVorhanden(): boolean {
    return this.medikamente.length > 0;
  }

  stopAlarm(): void {
    this.overlay?.stop();
  }

  onOverlayStopped(): void {
    this.nachricht = '🛑 Alarm wurde gestoppt. 💬 Bitte nehmen Sie Ihr Medikament in Ruhe.';
    setTimeout(() => {
      this.nachricht = '';
    }, 10000);
  }

  startErinnerung(): void {
    console.log('🔔 Erinnerungssystem wurde gestartet');
    this.nachricht = '📢 Das Erinnerungssystem ist jetzt aktiv. Sie werden zuverlässig erinnert.';

    this.erinnerung.start();

    setTimeout(() => {
      this.nachricht = '';
    }, 8000);
  }

  
}
