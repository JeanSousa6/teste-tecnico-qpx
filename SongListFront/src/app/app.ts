import { Component, signal, computed } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { ListaForm } from './lista-form/lista-form';

@Component({
  imports: [RouterOutlet , ListaForm],
  selector: 'app-root',     
  styleUrl: './app.scss',
  templateUrl: './app.html',
})
export class App {
  protected readonly title = signal('SongListFront');

  nomeUsuario = signal('Usuário - Teste');

  inicial = computed(() => this.nomeUsuario().charAt(0).toUpperCase());

  modalAberto = signal(false);

  abrirModal() {
    this.modalAberto.set(true);
  }

  fecharModal() {
    this.modalAberto.set(false);
  }
}
