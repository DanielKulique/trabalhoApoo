# Modulo Turma

## Diagrama de Caso de Uso

```mermaid
flowchart LR
    mestre((Mestre da Jornada))
    pedagogo((Pedagogo))

    uc1([Consultar Turma])
    uc2([Gerenciar Turma])
    uc3([Incluir Aluno])
    uc4([Remover Aluno])

    mestre --> uc1
    mestre --> uc2
    pedagogo --> uc2
    uc2 -.-> uc3
    uc2 -.-> uc4
```
