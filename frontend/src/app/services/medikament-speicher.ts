import { Injectable } from '@angular/core';
import { BehaviorSubject } from 'rxjs';

export interface Medikament {
  name: string;
  dosierung: string;
  uhrzeiten: string[];
  haeufigkeit: string;
  startdatum?: string;
  enddatum?: string;
  notizen?: string;
}

@Injectable({
  providedIn: 'root'
})
export class MedikamentSpeicherService {
  private readonly medikamentListe = new BehaviorSubject<Medikament[]>([]);
  medikamente$ = this.medikamentListe.asObservable();

  hinzufuegen(medikament: Medikament) {
    const aktuelleListe = this.medikamentListe.getValue();
    this.medikamentListe.next([...aktuelleListe, medikament]);
  }

  entfernen(index: number) {
    const aktuelleListe = this.medikamentListe.getValue();
    aktuelleListe.splice(index, 1);
    this.medikamentListe.next([...aktuelleListe]);
  }

  leeren() {
    this.medikamentListe.next([]);
  }
}
