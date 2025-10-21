import { bootstrapApplication } from '@angular/platform-browser';
import { appConfig } from './app/app.config';
import { App } from './app/app';

bootstrapApplication(App, appConfig)
  .then(() => console.log('App erfolgreich gestartet'))
  .catch((err) => console.error('Fehler beim Starten der App:', err));
