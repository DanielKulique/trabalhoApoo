# Modulo Missao

## Diagrama de Caso de Uso

```mermaid
flowchart LR
    explorador((Explorador))
    mestre((Mestre da Jornada))

    uc1([Concluir Missao])
    uc2([Consultar Mapa])
    uc3([Consultar Missao])
    uc4([Criar Missao])
    uc5([Personalizar Cenario])
    uc6([Realizar Missao])

    explorador --> uc1
    explorador --> uc2
    explorador --> uc3
    explorador --> uc5
    explorador --> uc6
    mestre --> uc4
```
