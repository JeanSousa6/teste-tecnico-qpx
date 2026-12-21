import { Component, inject, output } from '@angular/core';
import { ReactiveFormsModule, FormBuilder, FormArray } from '@angular/forms';
import { ListaService } from '../services/lista';


@Component({
  imports: [ReactiveFormsModule],
  selector: 'app-lista-form',
  styleUrl: './lista-form.scss',
  templateUrl: './lista-form.html',
})

export class ListaForm {
  
  cancelar = output<void>();
  salvo = output<void>();        

  private fb = inject(FormBuilder);

  form = this.fb.group({
    nome: [''],
    descricao: [''],
    musicas: this.fb.array([]),
  });


  get musicas() {
    return this.form.get('musicas') as FormArray;
  }

  adicionarMusica() {
    this.musicas.push(
      this.fb.group({
        titulo: [''],
        artista: [''],
      })
    );
  }

  private listaService = inject(ListaService);
   
  salvar() {
  this.listaService.criar(this.form.value).subscribe({
    next: () => {
      this.form.reset();
      this.musicas.clear();
      this.listaService.consultar();
      this.salvo.emit();      
    },
    error: (erro) => console.error('Erro ao salvar', erro),
  });
  
  }

}
