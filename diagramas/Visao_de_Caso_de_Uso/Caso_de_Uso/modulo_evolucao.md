# Modulo Evolucao

## Diagrama de Caso de Uso

```plantuml
@startuml
left to right direction

actor "Explorador" as explorador
actor "Mestre da Jornada" as mestre

rectangle "Sistema Gamificado de Atividades - Modulo Evolucao" as sistema {
    usecase "Consultar Conquistas" as uc_conquistas
    usecase "Consultar Evolucao de Poder" as uc_evolucao
    usecase "Consultar Ultima Atividade" as uc_ultima
}

explorador --> uc_conquistas
explorador --> uc_evolucao
explorador --> uc_ultima
mestre --> uc_evolucao

@enduml
```

