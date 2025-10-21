import { ComponentFixture, TestBed } from '@angular/core/testing';

import { MedikamentenListe } from './medikamenten-liste';

describe('MedikamentenListe', () => {
  let component: MedikamentenListe;
  let fixture: ComponentFixture<MedikamentenListe>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [MedikamentenListe]
    })
    .compileComponents();

    fixture = TestBed.createComponent(MedikamentenListe);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
