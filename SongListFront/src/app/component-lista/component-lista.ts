import { Component, inject, signal, OnInit } from '@angular/core';
import { ListaService, Lista } from '../services/lista';

@Component({
    imports: [],
    selector: 'app-component-lista',
    styleUrl: './component-lista.scss',
    templateUrl: './component-lista.html',
})
export class ComponentLista {
    private listaService = inject(ListaService);
    listas = this.listaService.listas;

    listaAberta = signal<Lista | null>(null);

    abrirMusicas(lista: Lista) {
        this.listaAberta.set(lista);
    }

    fecharMusicas() {
        this.listaAberta.set(null);
    }


    excluir(lista: Lista) {
        if (!confirm(`Excluir a lista "${lista.nome}"?`)) return;

        this.listaService.excluir(lista.nome).subscribe(() => {
            this.listaService.consultar();
        });
    }

    ngOnInit() {
        this.listaService.consultar();
    }
}
