import { ComponentFixture, TestBed } from '@angular/core/testing';

import { TipologieAdminComponent } from './tipologie-admin.component';

describe('TipologieAdminComponent', () => {
  let component: TipologieAdminComponent;
  let fixture: ComponentFixture<TipologieAdminComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [TipologieAdminComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(TipologieAdminComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
