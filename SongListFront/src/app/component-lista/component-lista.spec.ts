import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ComponentLista } from './component-lista';

describe('ComponentLista', () => {
  let component: ComponentLista;
  let fixture: ComponentFixture<ComponentLista>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ComponentLista],
    }).compileComponents();

    fixture = TestBed.createComponent(ComponentLista);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
