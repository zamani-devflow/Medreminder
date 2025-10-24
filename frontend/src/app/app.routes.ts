import { Routes } from '@angular/router';
import { Home } from './pages/home/home';
import { MedikamentFormComponent } from './pages/medikament-form/medikament-form';
import { MedikamentenListeComponent } from './pages/medikamenten-liste/medikamenten-liste';
import { ImpressumComponent } from './pages/impressum/impressum';
import { EinnahmeProtokollComponent } from './pages/einnahme-protokoll/einnahme-protokoll';

export const routes: Routes = [
  { path: '', component: Home },
  { path: 'medikament-hinzufuegen', component: MedikamentFormComponent },
  { path: 'medikamente', component: MedikamentenListeComponent },
  { path: 'impressum', component: ImpressumComponent },
  { path: 'protokoll', component: EinnahmeProtokollComponent }
];
