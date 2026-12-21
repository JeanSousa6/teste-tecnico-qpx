import { Injectable, inject, signal } from '@angular/core';   // ← signal
import { HttpClient } from '@angular/common/http';

export interface Musica {
  id: number;
  titulo: string;
  artista: string;
  album: string;
  ano: number;
  genero: string;
}

export interface Lista {
  id: number;
  nome: string;
  descricao: string;
  musicas: Musica[];
}

@Injectable({ providedIn: 'root' })
export class ListaService {
  private http = inject(HttpClient);
  private api = 'http://localhost:8080/lists';

  listas = signal<Lista[]>([]);    

  consultar() {                          
    this.listar().subscribe(dados => this.listas.set(dados));
  }

  listar() {
    return this.http.get<Lista[]>(this.api);
  }

  criar(lista: any) {
    return this.http.post(this.api, lista);
  }

  excluir(nome: string) {
    return this.http.delete<void>(`${this.api}/${encodeURIComponent(nome)}`);
  }
}