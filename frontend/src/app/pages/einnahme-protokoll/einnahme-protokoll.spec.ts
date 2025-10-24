import { ComponentFixture, TestBed } from '@angular/core/testing';

import { EinnahmeProtokoll } from './einnahme-protokoll';

describe('EinnahmeProtokoll', () => {
  let component: EinnahmeProtokoll;
  let fixture: ComponentFixture<EinnahmeProtokoll>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [EinnahmeProtokoll]
    })
    .compileComponents();

    fixture = TestBed.createComponent(EinnahmeProtokoll);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
