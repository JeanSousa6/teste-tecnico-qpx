import { Routes } from '@angular/router';
import { ListaForm  } from './lista-form/lista-form';
import { ComponentLista } from './component-lista/component-lista';

export const routes: Routes = [
    
        {path: '', component: ComponentLista },               
        {path: 'criarLista', component: ListaForm }
    
    ];


