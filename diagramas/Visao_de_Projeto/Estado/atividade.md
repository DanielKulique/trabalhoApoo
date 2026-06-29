# Atividade

## Diagrama de Estado - Classe Atividade

```plantuml
@startuml
[*] --> Criada : Professor.criarAtividade()

Criada --> Ativa : iniciar [dataInicio atingida] / sistema ativa atividade
Criada --> Cancelada : Professor.cancelar()

Ativa --> EmAvaliacao : encerrar [dataFim atingida] / encerrar participacoes
EmAvaliacao --> Concluida : avaliar [todos avaliados] / Professor.registrarEvolucao()
EmAvaliacao --> EmAvaliacao : reavaliar [pendentes] / Professor.registrarEvolucao()
Concluida --> Arquivada : arquivar [fim do ano letivo] / sistema arquiva

Cancelada --> [*]
Arquivada --> [*]

state "Ativa" as ativa_composta {
    [*] --> AguardandoParticipacao
    AguardandoParticipacao --> EmExecucao : Aluno.realizarAtividade()
    EmExecucao --> AguardandoParticipacao : retorno [outros alunos pendentes]
    EmExecucao --> PrazoEsgotado : timeout [dataFim atingida]
    PrazoEsgotado --> [*]
}

@enduml
```

