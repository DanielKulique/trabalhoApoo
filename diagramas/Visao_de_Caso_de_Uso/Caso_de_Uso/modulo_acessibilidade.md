# Modulo Acessibilidade

## Diagrama de Caso de Uso

```plantuml
@startuml
left to right direction

actor "Explorador" as explorador
actor "Mestre da Jornada" as mestre
actor "Pedagogo" as pedagogo

rectangle "Sistema Gamificado de Atividades - Modulo Acessibilidade" as sistema {
    usecase "Cadastrar Perfil" as uc_cadastrar
    usecase "Configurar Contraste" as uc_contraste
    usecase "Configurar Volume" as uc_volume
    usecase "Consultar Perfil" as uc_consultar
}

mestre --> uc_cadastrar
pedagogo --> uc_cadastrar
explorador --> uc_consultar
uc_cadastrar .> uc_contraste : <<include>>
uc_cadastrar .> uc_volume : <<include>>

@enduml
```

