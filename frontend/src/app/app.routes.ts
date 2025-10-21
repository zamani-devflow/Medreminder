import { Routes } from '@angular/router';
import { Home } from './pages/home/home';
import { MedikamentenListeComponent } from './pages/medikamenten-liste/medikamenten-liste';

export const routes: Routes = [
  { path: '', component: Home },
  { path: 'medikamente', component: MedikamentenListeComponent }
];
