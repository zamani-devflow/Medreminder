import { TestBed } from '@angular/core/testing';
import { MedikamentSpeicherService } from '../services/medikament-speicher';

describe('MedikamentSpeicherService', () => {
  let service: MedikamentSpeicherService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(MedikamentSpeicherService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
