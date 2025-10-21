import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatButtonModule } from '@angular/material/button';
import { MatSelectModule } from '@angular/material/select';
import { MedikamentSpeicherService,Medikament } from '../../services/medikament-speicher';

 
@Component({
  selector: 'app-medikament-form',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    MatFormFieldModule,
    MatInputModule,
    MatButtonModule,
    MatSelectModule
  ],
  templateUrl: './medikament-form.html',
  styleUrls: ['./medikament-form.scss']
})
export class MedikamentFormComponent {
  name: string = '';
  dosierung: string = '';
  uhrzeiten: string[] = ['08:00'];
  haeufigkeit: string = 'taeglich';
  startdatum?: string;
  enddatum?: string;
  notizen: string = '';

  constructor(private readonly speicher: MedikamentSpeicherService) {}

  uhrzeitHinzufuegen() {
    this.uhrzeiten.push('');
  }

  uhrzeitEntfernen(index: number) {
    this.uhrzeiten.splice(index, 1);
  }

  medikamentSpeichern() {
    const medikament: Medikament = {
      name: this.name,
      dosierung: this.dosierung,
      uhrzeiten: this.uhrzeiten.filter(zeit => zeit.trim() !== ''),
      haeufigkeit: this.haeufigkeit,
      startdatum: this.startdatum,
      enddatum: this.enddatum,
      notizen: this.notizen
    };

    this.speicher.hinzufuegen(medikament);
    console.log('Gespeichertes Medikament:', medikament);
  }
}
