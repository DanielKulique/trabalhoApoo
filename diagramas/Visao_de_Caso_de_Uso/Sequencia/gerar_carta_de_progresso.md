# Gerar Carta de Progresso

## Diagrama de Sequencia - Gerar Carta de Progresso SistemaIA

```plantuml
@startuml
autonumber

participant "ia : SistemaIA" as ia
participant "d : DiarioExplorador" as diario
participant "c : CartaProgresso" as carta
actor "prof : MestreJornada" as prof
participant "srv : ServicoEmail" as srv
actor "resp : Responsavel" as resp

ia -> ia : detectarFimDeCiclo()
activate ia
ia -> diario : listarExploradores()
activate diario
diario --> ia : listaExploradores
deactivate diario

loop para cada explorador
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

    ia -> prof : exibirPrevia()
    opt professor edita carta
        prof -> ia : solicitarEdicao()
        ia -> carta : atualizarConteudo()
        activate carta
        carta --> ia : conteudoAtualizado
        deactivate carta
    end

    prof -> ia : aprovarCarta()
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

