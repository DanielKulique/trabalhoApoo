# Modulo Avaliacao

## Diagrama de Caso de Uso

```plantuml
@startuml
left to right direction

actor "Mestre da Jornada" as mestre
actor "Pedagogo" as pedagogo
actor "SistemaIA" as sistemaia

rectangle "Sistema Gamificado de Atividades - Modulo Avaliacao" as sistema {
    usecase "Avaliar Aluno" as uc_avaliar
    usecase "Consultar Analise Estatistica" as uc_analise
    usecase "Consultar Carta de Progresso" as uc_carta
    usecase "Consultar Diario" as uc_diario
    usecase "Criar Emblema" as uc_emblema
}

mestre --> uc_avaliar
mestre --> uc_diario
pedagogo --> uc_analise
pedagogo --> uc_carta
sistemaia --> uc_carta
uc_avaliar .> uc_emblema : <<include>>

@enduml
```

