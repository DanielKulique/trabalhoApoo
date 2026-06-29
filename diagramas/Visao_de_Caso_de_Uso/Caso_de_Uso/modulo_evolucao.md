# Modulo Evolucao

## Diagrama de Caso de Uso

```plantuml
@startuml
left to right direction

actor "Aluno" as aluno
actor "Professor" as professor

rectangle "Sistema Gamificado de Atividades - Modulo Evolucao" as sistema {
    usecase "Consultar Conquistas" as uc_conquistas
    usecase "Consultar Colecao de Emblemas" as uc_emblemas
    usecase "Consultar Diario do Aluno" as uc_diario
    usecase "Consultar Evolucao de Poder" as uc_evolucao
    usecase "Consultar Ultima Atividade" as uc_ultima
}

aluno --> uc_conquistas
aluno --> uc_diario
aluno --> uc_evolucao
aluno --> uc_ultima
professor --> uc_diario
professor --> uc_evolucao

uc_conquistas .> uc_emblemas : <<include>>
uc_diario .> uc_conquistas : <<include>>
uc_diario .> uc_ultima : <<include>>

@enduml
```

