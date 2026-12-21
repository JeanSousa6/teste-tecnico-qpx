import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Injectable({ providedIn: 'root' })
export class ListaService {
  private http = inject(HttpClient);
  private api = 'http://localhost:8080/lists';

  criar(lista: any) {
    return this.http.post(this.api, lista);
  }
}