# Avaliacao

## Diagrama de Estado - Classe CartaProgresso

```plantuml
@startuml
[*] --> Gerando : Sistema IA.gerarCarta()

Gerando --> Gerada : [ha conquistas] / gerarTexto()
Gerando --> Gerada : [nenhuma conquista] / gerarMensagemIncentivo()
Gerando --> ErroProcessamento : [falha na IA] / registrarLog()

Gerada --> EmRevisao : Sistema IA.exibirPrevia() / aguardar aprovacao do Professor
EmRevisao --> Aprovada : Professor.aprovarCarta()
EmRevisao --> Editada : Professor.editarCarta() / conteudo atualizado
Editada --> Aprovada : Professor.aprovarCarta()
Aprovada --> Enviando : Sistema IA.enviarEmail()

Enviando --> Enviada : confirmar [envio confirmado] / marcarEnviada()
Enviando --> Pendente : falhar [falha no envio] / agendarRetentativa(24h)
Pendente --> Enviando : retentar [retentativa agendada disparada]
Pendente --> Cancelada : abortar [3 tentativas sem sucesso] / notificar Professor

Enviada --> [*]
Cancelada --> [*]
ErroProcessamento --> Gerando : retentar [2 horas depois]

@enduml
```

