# Classe Avaliacao

## Diagrama de Atividades - Operacao registrar

```mermaid
flowchart TD
    inicio([inicio])
    fim_sem_salvar([fim])
    fim_com_emblema([fim])
    fim_com_alerta([fim])

    subgraph lane_mestre["MestreJornada"]
        m1[selecionar explorador e missao]
        m2[escolher nivel]
    end

    subgraph lane_avaliacao["Avaliacao"]
        a1[receber dados]
        d1{dados validos?}
        a2[persistir avaliacao]
        d2{nivel >= AVENTUREIRO?}
    end

    subgraph lane_emblema["Emblema"]
        e1[gerar emblema]
        e2[associar ao Explorador]
    end

    subgraph lane_diario["DiarioExplorador"]
        d3[adicionar conquista]
        d4[atualizar linha do tempo]
        d5[registrar pendencia]
    end

    inicio --> m1 --> m2 --> a1 --> d1
    d1 -- nao --> fim_sem_salvar
    d1 -- sim --> a2 --> d2
    d2 -- sim --> e1 --> e2 --> d3 --> d4 --> fim_com_emblema
    d2 -- nao --> d5 --> fim_com_alerta
```
