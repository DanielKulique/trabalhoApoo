# Missao

## Diagrama de Estado - Classe Missao

```mermaid
stateDiagram-v2
    [*] --> Criada : MestreJornada.criarMissao()
    Criada --> Ativa : [dataInicio atingida] / sistema ativa missao
    Criada --> Cancelada : MestreJornada.cancelar()
    Ativa --> EmAvaliacao : [dataFim atingida] / encerrar participacoes
    EmAvaliacao --> Concluida : [todos avaliados] / MestreJornada.registrarEvolucao()
    EmAvaliacao --> EmAvaliacao : [pendentes] / MestreJornada.registrarEvolucao()
    Concluida --> Arquivada : [fim do ano letivo] / sistema arquiva
    Cancelada --> [*]
    Arquivada --> [*]

    state Ativa {
        [*] --> AguardandoParticipacao
        AguardandoParticipacao --> EmExecucao : Explorador.realizarMissao()
        EmExecucao --> AguardandoParticipacao : [outros exploradores pendentes]
        EmExecucao --> PrazoEsgotado : [dataFim atingida]
        PrazoEsgotado --> [*]
    }
```
