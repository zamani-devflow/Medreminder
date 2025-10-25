import 'zone.js';
import { bootstrapApplication } from '@angular/platform-browser';
import { appConfig } from './app/app.config';
import { App } from './app/app';

async function main() {
  try {
    await bootstrapApplication(App, appConfig);
    console.log('App erfolgreich gestartet');
  } catch (err) {
    console.error('Fehler beim Starten der App:', err);
  }
}

main();
