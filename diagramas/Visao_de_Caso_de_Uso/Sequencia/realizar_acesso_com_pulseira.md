# Realizar Acesso com Pulseira

## Diagrama de Sequencia - Acessar Sistema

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
id --> ctrl : acessoValido
deactivate id

alt codigo valido
    ctrl -> perfil : carregarPerfil()
    activate perfil
    perfil --> ctrl : dadosPerfil
    deactivate perfil

    ctrl -> ctrl : verificarDeficiencia()

    opt possuiDeficiencia
        ctrl -> eq : ativar()
        activate eq
        eq --> ctrl : apoioAtivado
        deactivate eq
    end

    alt primeiroAcesso
        ctrl -> aluno : exibirTelaEscolhaAvatar()
        aluno -> ctrl : informarAvatar()
        ctrl -> perfil : salvarAvatar()
        activate perfil
        perfil --> ctrl : avatarSalvo
        deactivate perfil
    else acesso recorrente
        ctrl -> ctrl : manterAvatarAtual()
    end

    ctrl -> ctrl : carregarTelaInicial()
    ctrl -> aluno : exibirMapaTesouro()
else codigo invalido
    ctrl -> aluno : exibirErroCodigoInvalido()
end

deactivate ctrl
@enduml
```

