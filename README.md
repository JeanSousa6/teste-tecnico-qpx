### Readme - Teste Aplicação Full Stack

* 🅰️ Angular(v22.3.2) + 🍃☕︎Spring Boot(4.2.0)
* Collection para importação:  [Postman Json](/Collection-Postman) 📎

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