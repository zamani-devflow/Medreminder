import { Component, EventEmitter, Output } from '@angular/core';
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

  @Output() stopped = new EventEmitter<void>(); // 🔔 Event wird definiert

  open(audioSrc: string, text?: string) {
    this.text = text ?? this.text;
    this.visible = true;
    this.audio = new Audio(audioSrc);
    this.audio.loop = true;
    this.audio.play().catch(err => console.error('Audio-Fehler:', err));
  }

  stop() {
    if (this.audio) {
      this.audio.pause();
      this.audio.currentTime = 0;
    }
    this.visible = false;
    this.stopped.emit(); // 🔔 Event wird ausgelöst
  }
}
