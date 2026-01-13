import { ComponentFixture, TestBed } from '@angular/core/testing';

import { GestioneCarteComponent } from './gestione-carte.component';

describe('GestioneCarteComponent', () => {
  let component: GestioneCarteComponent;
  let fixture: ComponentFixture<GestioneCarteComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [GestioneCarteComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(GestioneCarteComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
