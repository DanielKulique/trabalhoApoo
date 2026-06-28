# Missao

## Diagrama de Estado - Classe Missao

```plantuml
@startuml
[*] --> Criada : MestreJornada.criarMissao()

Criada --> Ativa : iniciar [dataInicio atingida] / sistema ativa missao
Criada --> Cancelada : MestreJornada.cancelar()

Ativa --> EmAvaliacao : encerrar [dataFim atingida] / encerrar participacoes
EmAvaliacao --> Concluida : avaliar [todos avaliados] / MestreJornada.registrarEvolucao()
EmAvaliacao --> EmAvaliacao : reavaliar [pendentes] / MestreJornada.registrarEvolucao()
Concluida --> Arquivada : arquivar [fim do ano letivo] / sistema arquiva

Cancelada --> [*]
Arquivada --> [*]

state "Ativa" as ativa_composta {
    [*] --> AguardandoParticipacao
    AguardandoParticipacao --> EmExecucao : Explorador.realizarMissao()
    EmExecucao --> AguardandoParticipacao : retorno [outros exploradores pendentes]
    EmExecucao --> PrazoEsgotado : timeout [dataFim atingida]
    PrazoEsgotado --> [*]
}

@enduml
```

