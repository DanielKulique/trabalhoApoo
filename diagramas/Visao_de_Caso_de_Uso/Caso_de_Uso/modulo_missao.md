# Modulo Missao

## Diagrama de Caso de Uso

```plantuml
@startuml
left to right direction

actor "Explorador" as explorador
actor "Mestre da Jornada" as mestre

rectangle "Sistema Gamificado de Atividades - Modulo Missao" as sistema {
    usecase "Concluir Missao" as uc_concluir
    usecase "Consultar Mapa" as uc_mapa
    usecase "Consultar Missao" as uc_consultar
    usecase "Criar Missao" as uc_criar
    usecase "Personalizar Cenario" as uc_cenario
    usecase "Realizar Missao" as uc_realizar
}

explorador --> uc_concluir
explorador --> uc_mapa
explorador --> uc_consultar
explorador --> uc_cenario
explorador --> uc_realizar
mestre --> uc_criar

@enduml
```

