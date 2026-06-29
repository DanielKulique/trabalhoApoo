# Modulo Atividade

## Diagrama de Caso de Uso

```plantuml
@startuml
left to right direction
skinparam nodesep 70
skinparam ranksep 70

actor "Aluno" as aluno
actor "Professor" as professor

rectangle "Sistema Gamificado de Atividades - Modulo Atividade" {
    usecase "Consultar Mapa" as uc_mapa
    usecase "Consultar Atividade" as uc_consultar
    usecase "Realizar Atividade" as uc_realizar
    usecase "Criar Atividade" as uc_criar
}

aluno --> uc_mapa
aluno --> uc_consultar
aluno --> uc_realizar
professor --> uc_criar

@enduml
```

## Relacionamentos Internos

```plantuml
@startuml
top to bottom direction
skinparam nodesep 55
skinparam ranksep 55

usecase "Consultar Mapa" as uc_mapa
usecase "Consultar Atividade" as uc_consultar
usecase "Realizar Atividade" as uc_realizar
usecase "Concluir Atividade" as uc_concluir
usecase "Personalizar Cenario" as uc_cenario
usecase "Criar Atividade" as uc_criar
usecase "Definir Duracao\nda Atividade" as uc_duracao
usecase "Selecionar Turmas\nParticipantes" as uc_turmas

uc_mapa .> uc_consultar : <<include>>
uc_realizar .> uc_consultar : <<include>>
uc_concluir .> uc_realizar : <<extend>>
uc_cenario .> uc_mapa : <<extend>>
uc_criar .> uc_duracao : <<include>>
uc_criar .> uc_turmas : <<include>>

@enduml
```

