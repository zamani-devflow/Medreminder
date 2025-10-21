import { ComponentFixture, TestBed } from '@angular/core/testing';

import { MedikamentenListeComponent } from './medikamenten-liste';

describe('MedikamentenListe', () => {
  let component: MedikamentenListeComponent;
  let fixture: ComponentFixture<MedikamentenListeComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [MedikamentenListeComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(MedikamentenListeComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
