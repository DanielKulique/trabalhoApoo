# Modulo Evolucao

## Diagrama de Caso de Uso

```mermaid
flowchart LR
    explorador((Explorador))
    mestre((Mestre da Jornada))

    uc1([Consultar Conquistas])
    uc2([Consultar Evolucao de Poder])
    uc3([Consultar Ultima Atividade])

    explorador --> uc1
    explorador --> uc2
    explorador --> uc3
    mestre --> uc2
```
