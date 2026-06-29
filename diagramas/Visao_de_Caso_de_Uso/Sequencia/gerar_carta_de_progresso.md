# Gerar Carta de Progresso

## Diagrama de Sequencia - Gerar Carta de Progresso Sistema IA

```plantuml
@startuml
autonumber

participant "ia : Sistema IA" as ia
participant "d : DiarioAluno" as diario
participant "c : CartaProgresso" as carta
actor "professor : Professor" as professor
participant "srv : ServicoEmail" as srv
actor "resp : Responsavel" as resp

ia -> ia : detectarFimDeCiclo()
activate ia
ia -> diario : listarAlunos()
activate diario
diario --> ia : listaAlunos
deactivate diario

loop para cada aluno
    ia -> diario : coletarHistorico()
    activate diario
    diario --> ia : historicoConsolidado
    deactivate diario

    ia -> ia : analisarDesempenho()

    alt ha conquistas
        ia -> carta : gerarTexto()
        activate carta
        carta --> ia : cartaGerada
        deactivate carta
    else nenhuma conquista
        ia -> carta : gerarMensagemIncentivo()
        activate carta
        carta --> ia : cartaComIncentivo
        deactivate carta
    end

    ia -> professor : exibirPrevia()
    opt professor edita carta
        professor -> ia : solicitarEdicao()
        ia -> carta : atualizarConteudo()
        activate carta
        carta --> ia : conteudoAtualizado
        deactivate carta
    end

    professor -> ia : aprovarCarta()
    ia -> srv : enviarEmail()
    activate srv
    srv --> ia : statusEnvio
    deactivate srv

    alt envio ok
        ia -> carta : marcarEnviada()
        ia -> resp : cartaRecebida()
    else falha no envio
        ia -> carta : agendarRetentativa(24h)
    end
end

deactivate ia
@enduml
```

