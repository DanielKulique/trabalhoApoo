# Avaliacao

## Diagrama de Estado - Classe CartaProgresso

```mermaid
stateDiagram-v2
    [*] --> Gerada : SistemaIA.gerarCarta() / texto redigido automaticamente
    Gerada --> EmRevisao : SistemaIA.exibirPrevia() / aguardar aprovacao do Mestre
    EmRevisao --> Aprovada : MestreJornada.aprovarCarta()
    EmRevisao --> Editada : MestreJornada.editarCarta() / conteudo atualizado
    Editada --> Aprovada : MestreJornada.aprovarCarta()
    Aprovada --> Enviando : SistemaIA.enviarEmail()
    Enviando --> Enviada : [envio confirmado] / marcarEnviada()
    Enviando --> Pendente : [falha no envio] / agendarRetentativa(24h)
    Pendente --> Enviando : [retentativa agendada disparada]
    Pendente --> Cancelada : [3 tentativas sem sucesso] / notificar Mestre
    Enviada --> [*]
    Cancelada --> [*]

    state Gerada {
        [*] --> GeradaComConquistas
        GeradaComConquistas --> GeradaComIncentivo : [nenhuma conquista] / gerar mensagem motivacional
        GeradaComIncentivo --> GeradaComConquistas : [ha conquistas no ciclo]
    }

    state Enviando {
        [*] --> AguardandoServidor
        AguardandoServidor --> Confirmada : [servidor respondeu OK]
        AguardandoServidor --> ErroEnvio : [timeout ou falha SMTP]
    }
```
