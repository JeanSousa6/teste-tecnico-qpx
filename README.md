### Readme - Teste Aplicação Full Stack

* 🅰️ Angular(v22.3.2) + 🍃☕︎Spring Boot(4.2.0) + H2 Database ⛁
* Collection para importação:  [Postman Json](/Collection-Postman) 📎

1. Executar aplicação backend porta:8080

Ir até:

```
cd SongListApi/src/main/java/com/QpxTest/SongListApi/SongListApiApplication.java

executar SongListApiApplication.java
```

2. Executar aplicação front porta:4200

```
cd /SongListFront 
executar: ng serve
```


------

#### Entidades 

##### 1 : N

 ```mermaid
classDiagram
    direction LR
    class Lista {
        +String nome
        +String descricao
    }
    class Musica {
        +String titulo
        +String artista
        +String album
        +Integer ano
        +String genero
    }
    Lista "1" --> "0..* N"  Musica : contém
```
-----

#### Desing front-end 

* Listas

![Song List - Listas](/SongListFront/src/assets/Listas.png)


![Song List - Modal](/SongListFront/src/assets/Modal.png)

![Song List - Músicas](/SongListFront/src/assets/Musicas.png)


-----

##### Pendências

1. Autenticação (só foi implementado a geração de tokens JWT - não há essa função via front e nos endpoints da aplicação)
2. Teste da Autenticação
3. Ajustes no Front - nav bar a direita ainda estático
4. Validação da lista igual no backend da aplicação

----
