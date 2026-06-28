# Modulo Acessibilidade

## Diagrama de Caso de Uso

```mermaid
flowchart LR
    explorador((Explorador))
    mestre((Mestre da Jornada))
    pedagogo((Pedagogo))

    uc1([Cadastrar Perfil])
    uc2([Configurar Contraste])
    uc3([Configurar Volume])
    uc4([Consultar Perfil])

    mestre --> uc1
    pedagogo --> uc1
    explorador --> uc4
    uc1 -.-> uc2
    uc1 -.-> uc3
```
