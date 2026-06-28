# Modulo Pessoal

## Diagrama de Caso de Uso

```mermaid
flowchart LR
    explorador((Explorador))
    mestre((Mestre da Jornada))

    uc1([Cadastrar Aluno])
    uc2([Cadastrar Professor])
    uc3([Consultar Avatar])
    uc4([Personalizar Perfil])
    uc5([Realizar Acesso])
    uc6([Realizar Login])

    mestre --> uc1
    mestre --> uc2
    explorador --> uc3
    explorador --> uc4
    explorador --> uc5
    explorador --> uc6
```
