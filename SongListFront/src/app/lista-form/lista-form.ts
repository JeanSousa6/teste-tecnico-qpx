import { Component, inject, output} from '@angular/core';
import { ReactiveFormsModule , FormBuilder } from '@angular/forms';
import { App } from '../app';

@Component({
  imports: [ReactiveFormsModule],
  selector: 'app-lista-form',
  styleUrl: './lista-form.scss',
  templateUrl: './lista-form.html',
})
export class ListaForm {
   private fb = inject(FormBuilder);

  form = this.fb.group({
    nome: [''],
    descricao: [''],
  });

  cancelar = output<void>();

}
