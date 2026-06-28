# Avaliar Aluno

## Diagrama de Sequencia - Registrar Evolucao do Poder

```plantuml
@startuml
autonumber

actor "prof : MestreJornada" as prof
participant "ctrl : ControladorAvaliacao" as ctrl
participant "m : Missao" as missao
participant "a : Avaliacao" as avaliacao
participant "e : Emblema" as emblema
participant "d : DiarioExplorador" as diario

prof -> ctrl : selecionarExploradorEMissao()
activate ctrl
ctrl -> missao : verificarPrazo()
activate missao
missao --> ctrl : prazoValido
deactivate missao

alt missao dentro do prazo
    ctrl -> prof : exibirEscalaConquista()
    prof -> ctrl : atribuirNivel(nivel)

    ctrl -> avaliacao : registrar()
    activate avaliacao
    avaliacao -> avaliacao : validarDados()
    avaliacao --> ctrl : avaliacaoRegistrada
    deactivate avaliacao

    alt nivel maior ou igual AVENTUREIRO
        ctrl -> emblema : gerarEmblema()
        activate emblema
        emblema --> ctrl : emblemaGerado
        deactivate emblema

        ctrl -> diario : adicionarConquista()
        activate diario
        diario --> ctrl : diarioAtualizado
        deactivate diario
    else nivel EM_TREINAMENTO
        ctrl -> diario : registrarPendencia()
        activate diario
        diario --> ctrl : pendenciaRegistrada
        deactivate diario
        ctrl -> prof : sugerirAcompanhamento()
    end

    ctrl -> prof : confirmarRegistro()
else missao fora do prazo
    ctrl -> prof : exibirErroPrazoEncerrado()
end

deactivate ctrl
@enduml
```

