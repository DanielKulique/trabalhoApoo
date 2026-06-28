# Modulo Avaliacao

## Diagrama de Caso de Uso

```mermaid
flowchart LR
    mestre((Mestre da Jornada))
    pedagogo((Pedagogo))
    sistemaia((SistemaIA))

    uc1([Avaliar Aluno])
    uc2([Consultar Analise Estatistica])
    uc3([Consultar Carta de Progresso])
    uc4([Consultar Diario])
    uc5([Criar Emblema])

    mestre --> uc1
    mestre --> uc4
    pedagogo --> uc2
    pedagogo --> uc3
    uc1 -.-> uc5
    sistemaia --> uc3
```
