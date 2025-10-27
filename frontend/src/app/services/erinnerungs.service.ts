import { Injectable } from '@angular/core';
import { Subject } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class ErinnerungsService {
  public alarm$ = new Subject<{ name: string; audio: string }>();
  private intervalId?: number;

  start(intervalMs = 10000) {
    if (this.intervalId) return;
    this.intervalId = window.setInterval(() => this.check(), intervalMs);
    console.log('⏳ Erinnerungssystem gestartet');
  }

  stop() {
    if (!this.intervalId) return;
    clearInterval(this.intervalId);
    this.intervalId = undefined;
    console.log('⏹️ Erinnerungssystem gestoppt');
  }

  private check() {
    const jetzt = new Date();
    const heute = jetzt.toISOString().split('T')[0];
    const meds = JSON.parse(localStorage.getItem('medikamente') || '[]');

    for (const med of meds) {
      if (!med.uhrzeiten?.length) continue;
      if (med.erinnertAm === heute) continue;

      for (const zeit of med.uhrzeiten) {
        const [h, m] = zeit.split(':').map(Number);
        const ziel = new Date(jetzt);
        ziel.setHours(h, m, 0, 0);
        const diff = ziel.getTime() - jetzt.getTime();

        if (diff <= 10000 && diff >= -300000) {
          if ('Notification' in window && Notification.permission === 'granted') {
            new Notification('💊 Erinnerung', {
              body: `${med.name} jetzt einnehmen`,
              requireInteraction: true
            });
          }
          this.alarm$.next({ name: med.name, audio: '/assets/alarm.mp3' });
          med.erinnertAm = heute;
          localStorage.setItem('medikamente', JSON.stringify(meds));
          break;
        }
      }
    }
  }

  triggerNow(name = 'TestMed') {
    this.alarm$.next({ name, audio: '/assets/alarm.mp3' });
  }
}
