# Modulo Acessibilidade

## Diagrama de Caso de Uso

```plantuml
@startuml
left to right direction

actor "Aluno" as aluno
actor "Professor" as professor
actor "Pedagogo" as pedagogo

rectangle "Sistema Gamificado de Atividades - Modulo Acessibilidade" as sistema {
    usecase "Cadastrar Perfil" as uc_cadastrar
    usecase "Ativar Equipamento de Apoio" as uc_apoio
    usecase "Consultar Perfil" as uc_consultar
    usecase "Realizar Acesso" as uc_acesso
    usecase "Aplicar Interface Acessivel" as uc_interface
}

professor --> uc_cadastrar
pedagogo --> uc_cadastrar
aluno --> uc_consultar
aluno --> uc_acesso

' Relacionamento EXTEND: Seta aponta do opcional PARA o fluxo base
uc_apoio .> uc_cadastrar : <<extend>>
uc_acesso .> uc_interface : <<include>>
uc_interface .> uc_apoio : <<include>>

@enduml
```
