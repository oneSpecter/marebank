import { ComponentFixture, TestBed } from '@angular/core/testing';

import { TransazioniAdminComponent } from './transazioni-admin.component';

describe('TransazioniAdminComponent', () => {
  let component: TransazioniAdminComponent;
  let fixture: ComponentFixture<TransazioniAdminComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [TransazioniAdminComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(TransazioniAdminComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
