import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CreaAdminComponent } from './crea-admin.component';

describe('CreaAdminComponent', () => {
  let component: CreaAdminComponent;
  let fixture: ComponentFixture<CreaAdminComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CreaAdminComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(CreaAdminComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
