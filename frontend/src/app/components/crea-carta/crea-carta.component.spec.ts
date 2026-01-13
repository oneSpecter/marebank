import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CreaCartaComponent } from './crea-carta.component';

describe('CreaCartaComponent', () => {
  let component: CreaCartaComponent;
  let fixture: ComponentFixture<CreaCartaComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CreaCartaComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(CreaCartaComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
