# Avaliacao

## Diagrama de Estado - Classe CartaProgresso

```plantuml
@startuml
[*] --> Gerada : SistemaIA.gerarCarta() / texto redigido automaticamente

Gerada --> EmRevisao : SistemaIA.exibirPrevia() / aguardar aprovacao do Mestre
EmRevisao --> Aprovada : MestreJornada.aprovarCarta()
EmRevisao --> Editada : MestreJornada.editarCarta() / conteudo atualizado
Editada --> Aprovada : MestreJornada.aprovarCarta()
Aprovada --> Enviando : SistemaIA.enviarEmail()

Enviando --> Enviada : confirmar [envio confirmado] / marcarEnviada()
Enviando --> Pendente : falhar [falha no envio] / agendarRetentativa(24h)
Pendente --> Enviando : retentar [retentativa agendada disparada]
Pendente --> Cancelada : abortar [3 tentativas sem sucesso] / notificar Mestre

Enviada --> [*]
Cancelada --> [*]

state "Gerada" as gerada_composta {
    [*] --> GeradaComConquistas
    GeradaComConquistas --> GeradaComIncentivo : classificar [nenhuma conquista] / gerar mensagem motivacional
    GeradaComIncentivo --> GeradaComConquistas : classificar [ha conquistas no ciclo]
}

state "Enviando" as enviando_composto {
    [*] --> AguardandoServidor
    AguardandoServidor --> Confirmada : retorno [servidor respondeu OK]
    AguardandoServidor --> ErroEnvio : timeout [timeout ou falha SMTP]
}

@enduml
```

