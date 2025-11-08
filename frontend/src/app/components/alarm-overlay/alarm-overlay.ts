import { Component, EventEmitter, Output, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatButtonModule } from '@angular/material/button';

@Component({
  selector: 'app-alarm-overlay',
  standalone: true,
  imports: [CommonModule, MatButtonModule],
  templateUrl: './alarm-overlay.html',
  styleUrls: ['./alarm-overlay.scss']
})
export class AlarmOverlayComponent {
  visible = false;
  text = 'Zeit für dein Medikament!';
  private audio?: HTMLAudioElement;

  @Output() stopped = new EventEmitter<void>();

  constructor(private cdr: ChangeDetectorRef) {}

  // 🔔 Alarm starten
  open(audioSrc: string, text?: string): void {
    console.log('🔔 open() wurde aufgerufen');
    this.text = text ?? this.text;
    this.visible = true;
    this.cdr.detectChanges();

    // ⏹️ Vorherige Audio-Instanz stoppen
    if (this.audio) {
      console.log('⏹️ Vorherige Audio-Instanz wird gestoppt');
      this.audio.pause();
      this.audio.currentTime = 0;
      this.audio = undefined;
    }

    this.audio = new Audio(audioSrc);
    this.audio.loop = true;
    this.audio.play()
      .then(() => console.log('▶️ Audio gestartet'))
      .catch(err => console.error('❌ Audio-Fehler:', err));
  }

  // 🛑 Alarm stoppen
  stop(): void {
    console.log('🛑 stop() wurde aufgerufen');
    if (this.audio) {
      console.log('⏹️ Audio gestoppt');
      this.audio.pause();
      this.audio.currentTime = 0;
      this.audio = undefined;
    }
    this.visible = false;
    this.stopped.emit();
  }
}
