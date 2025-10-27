import { Component, OnInit } from '@angular/core';
import { CommonModule, NgIf, NgForOf } from '@angular/common';
import { MatCardModule } from '@angular/material/card';
import { MatIconModule } from '@angular/material/icon';
import { MatButtonModule } from '@angular/material/button';
import { MedikamentSpeicherService, Medikament } from '../../services/medikament-speicher';

@Component({
  selector: 'app-medikamenten-liste',
  standalone: true,
  imports: [
    CommonModule,
    NgIf,
    NgForOf,
    MatCardModule,
    MatIconModule,
    MatButtonModule
  ],
  templateUrl: './medikamenten-liste.html',
  styleUrls: ['./medikamenten-liste.scss']
})
export class MedikamentenListeComponent implements OnInit {
  medikamente: Medikament[] = [];

  constructor(private readonly speicher: MedikamentSpeicherService) {
    this.speicher.medikamente$.subscribe(liste => {
      this.medikamente = liste;
    });
  }

  ngOnInit(): void {
    // ⏱️ Alle 10 Sekunden prüfen, ob ein Medikament fällig ist
    setInterval(() => {
      const jetzt = new Date();
      const heute = jetzt.toISOString().split('T')[0];

      for (const med of this.medikamente) {
        if (!med.uhrzeiten || med.uhrzeiten.length === 0) continue;

        const wurdeHeuteErinnert = (med as any).erinnertAm === heute;
        if (wurdeHeuteErinnert) continue;

        for (const zeit of med.uhrzeiten) {
          console.log(`⏱️ Prüfung für ${med.name} um ${zeit}`);

          const [stunden, minuten] = zeit.split(':').map(Number);
          const zielzeit = new Date();
          zielzeit.setHours(stunden, minuten, 0, 0);

          const diff = zielzeit.getTime() - jetzt.getTime();

          if (diff <= 0) {
            console.log(`🔔 Erinnerung ausgelöst für ${med.name} um ${zeit}`);
            this.onMedikamentGespeichert();
            (med as any).erinnertAm = heute;
            break;
          }
        }
      }
    }, 10000);

    // 🔔 Einmalige Prüfung ob Notification erlaubt ist
    Notification.requestPermission().then(p => {
      console.log('🔔 Notification permission:', p);
    });

    // 🧪 Manueller Test nach 5 Sekunden
    //setTimeout(() => {
      //console.log('🧪 Manueller Test wird ausgeführt');
      //this.onMedikamentGespeichert();
   // }, 5000);
  }

  entfernen(index: number): void {
    this.speicher.entfernen(index);
  }

  leeren(): void {
    this.speicher.leeren();
  }

  // ✅ Methode für Alarm + Notification
  onMedikamentGespeichert(): void {
    console.log('✅ onMedikamentGespeichert wurde aufgerufen');
    this.playAlarm();
    this.showNotification();
  }

  // 🔊 Ton abspielen
  private playAlarm(): void {
    const audio = new Audio('assets/alarm.mp3');
    audio.play().catch(err => console.error('❌ Audio konnte nicht abgespielt werden:', err));
  }

  // 🔔 Browser-Benachrichtigung anzeigen
  private showNotification(): void {
    if ('Notification' in globalThis) {
      Notification.requestPermission().then(permission => {
        if (permission === 'granted') {
          new Notification('Medikament Erinnerung', {
            body: 'Es ist Zeit, dein Medikament einzunehmen.',
            icon: 'assets/med-icon.png'
          });
        } else {
          console.warn('❌ Notification nicht erlaubt:', permission);
        }
      });
    } else {
      console.warn('❌ Notification API nicht verfügbar');
    }
  }
}
