# Realizar Acesso com Pulseira

## Diagrama de Comunicacao

```plantuml
@startuml
autonumber

actor "aluno : Explorador" as aluno
participant "ctrl : ControladorAcesso" as ctrl
participant "id : IdentidadeDigital" as id
participant "perfil : PerfilHeroi" as perfil
participant "eq : EquipamentoApoio" as eq

aluno -> ctrl : aproximarPulseira(codigoNFC)
activate ctrl
ctrl -> id : validarAcesso(codigo)
activate id
id --> ctrl : identidade confirmada
deactivate id
ctrl -> perfil : carregarPerfil(exploradorId)
activate perfil
perfil --> ctrl : dadosPerfil
deactivate perfil
ctrl -> ctrl : verificarDeficiencia()
ctrl -> eq : ativar()
activate eq
eq --> ctrl : equipamento configurado
deactivate eq
ctrl -> aluno : escolherAvatar()
aluno -> ctrl : salvarAvatar()
ctrl -> aluno : exibirMapaTesouro()
deactivate ctrl

@enduml
```

