# Modulo Turma

## Diagrama de Caso de Uso

```plantuml
@startuml
left to right direction
skinparam nodesep 70
skinparam ranksep 70

actor "Professor" as professor
actor "Pedagogo" as pedagogo

rectangle "Sistema Gamificado de Atividades - Modulo Turma" {
    usecase "Consultar Turma" as uc_consultar
    usecase "Gerenciar Turma" as uc_gerenciar
    usecase "Balancear Turma" as uc_balancear
    usecase "Definir Turno e\nAno Letivo" as uc_turno_ano
}

professor --> uc_consultar
professor --> uc_gerenciar
pedagogo --> uc_consultar
pedagogo --> uc_gerenciar
pedagogo --> uc_balancear

@enduml
```

## Relacionamentos Internos

```plantuml
@startuml
top to bottom direction
skinparam nodesep 55
skinparam ranksep 55

usecase "Gerenciar Turma" as uc_gerenciar
usecase "Incluir Aluno" as uc_incluir
usecase "Remover Aluno" as uc_remover
usecase "Definir Turno e\nAno Letivo" as uc_turno_ano
usecase "Balancear Turma" as uc_balancear
usecase "Validar Limite\nde Alunos" as uc_limite

uc_gerenciar .> uc_incluir : <<include>>
uc_gerenciar .> uc_remover : <<include>>
uc_gerenciar .> uc_turno_ano : <<include>>
uc_balancear .> uc_limite : <<include>>

@enduml
```

