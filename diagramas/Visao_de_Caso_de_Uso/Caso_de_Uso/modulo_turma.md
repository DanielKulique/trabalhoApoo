# Modulo Turma

## Diagrama de Caso de Uso

```plantuml
@startuml
left to right direction

actor "Mestre da Jornada" as mestre
actor "Pedagogo" as pedagogo

rectangle "Sistema Gamificado de Atividades - Modulo Turma" as sistema {
    usecase "Consultar Turma" as uc_consultar
    usecase "Gerenciar Turma" as uc_gerenciar
    usecase "Incluir Aluno" as uc_incluir
    usecase "Remover Aluno" as uc_remover
}

mestre --> uc_consultar
mestre --> uc_gerenciar
pedagogo --> uc_gerenciar
uc_gerenciar .> uc_incluir : <<include>>
uc_gerenciar .> uc_remover : <<include>>

@enduml
```

