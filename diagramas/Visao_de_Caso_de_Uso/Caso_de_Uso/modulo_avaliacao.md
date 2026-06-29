# Modulo Avaliacao

## Diagrama de Caso de Uso

```plantuml
@startuml
left to right direction
skinparam nodesep 80
skinparam ranksep 70

actor "Professor" as professor
actor "Pedagogo"          as pedagogo
actor "Sistema IA"         as sistemaia
actor "Responsável"       as responsavel

rectangle "Sistema Gamificado de Atividades - Modulo Avaliacao" {
    usecase "Consultar Diario" as uc_diario
    usecase "Consultar Atividade\nRealizada" as uc_atividade
    usecase "Consultar Analise\nEstatistica" as uc_analise
    usecase "Gerar Carta\nde Progresso" as uc_gerar_carta
    usecase "Consultar Carta\nde Progresso" as uc_consultar_carta
}

professor --> uc_diario
professor --> uc_atividade
professor --> uc_gerar_carta

pedagogo --> uc_diario
pedagogo --> uc_analise

sistemaia  --> uc_gerar_carta
responsavel --> uc_consultar_carta

@enduml
```

## Relacionamentos Internos - Diario e Avaliacao

```plantuml
@startuml
top to bottom direction
skinparam nodesep 55
skinparam ranksep 55

usecase "Consultar Diario" as uc_diario
usecase "Consultar Atividade\nRealizada" as uc_atividade
usecase "Atribuir Nivel\nSemanal" as uc_nivel_semanal
usecase "Alterar Nivel\nAlcancado" as uc_alterar_nivel
usecase "Adicionar\nObservacoes" as uc_observacoes

uc_nivel_semanal .> uc_diario : <<extend>>
uc_atividade .> uc_diario : <<extend>>
uc_alterar_nivel .> uc_atividade : <<extend>>
uc_observacoes .> uc_atividade : <<extend>>

@enduml
```

## Relacionamentos Internos - Analise e Carta

```plantuml
@startuml
top to bottom direction
skinparam nodesep 55
skinparam ranksep 55

usecase "Consultar Analise\nEstatistica" as uc_analise
usecase "Filtrar por Periodo" as uc_filtrar_periodo
usecase "Consultar Diario" as uc_diario
usecase "Gerar Carta\nde Progresso" as uc_gerar_carta
usecase "Consultar Carta\nde Progresso" as uc_consultar_carta

uc_analise .> uc_filtrar_periodo : <<include>>
uc_gerar_carta .> uc_diario : <<include>>
uc_consultar_carta .> uc_gerar_carta : <<extend>>

@enduml
```

