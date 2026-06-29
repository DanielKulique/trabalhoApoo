# Avaliar Aluno

## Diagrama de Sequencia - Registrar Evolucao do Poder

```plantuml
@startuml
autonumber

actor "professor : Professor" as professor
participant "ctrl : ControladorAvaliacao" as ctrl
participant "m : Atividade" as atividade
participant "a : Avaliacao" as avaliacao
participant "e : Emblema" as emblema
participant "d : DiarioAluno" as diario

professor -> ctrl : selecionarAlunoEAtividade()
activate ctrl
ctrl -> atividade : verificarPrazo()
activate atividade
atividade --> ctrl : prazoValido
deactivate atividade

alt atividade dentro do prazo
    ctrl -> professor : exibirEscalaConquista()
    professor -> ctrl : atribuirNivel(nivel)

    ctrl -> avaliacao : registrar()
    activate avaliacao
    avaliacao -> avaliacao : validarDados()
    avaliacao --> ctrl : avaliacaoRegistrada
    deactivate avaliacao

    alt nivel maior ou igual COMPETENTE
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
        ctrl -> professor : sugerirAcompanhamento()
    end

    ctrl -> professor : confirmarRegistro()
else atividade fora do prazo
    ctrl -> professor : exibirErroPrazoEncerrado()
end

deactivate ctrl
@enduml
```

