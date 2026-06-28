# Gerar Carta de Progresso

## Diagrama de Sequencia - Gerar Carta de Progresso SistemaIA

```mermaid
sequenceDiagram
    participant ia as "ia : SistemaIA"
    participant d as "d : DiarioExplorador"
    participant c as "c : CartaProgresso"
    participant prof as "prof : MestreJornada"
    participant srv as "srv : ServicoEmail"
    participant resp as "resp : Responsavel"

    ia->>ia: detectarFimDeCiclo()
    ia->>d: listarExploradores()
    d-->>ia: listaExploradores

    loop para cada explorador
        ia->>d: coletarHistorico()
        d-->>ia: historicoConsolidado
        ia->>ia: analisarDesempenho()
        alt ha conquistas
            ia->>c: gerarTexto()
            c-->>ia: cartaGerada
        else nenhuma conquista
            ia->>c: gerarMensagemIncentivo()
            c-->>ia: cartaComIncentivo
        end
        ia-->>prof: exibirPrevia()
        opt professor edita carta
            prof->>ia: solicitarEdicao()
            ia->>c: atualizarConteudo()
            c-->>ia: conteudoAtualizado
        end
        prof->>ia: aprovarCarta()
        ia->>srv: enviarEmail()
        srv-->>ia: statusEnvio
        alt envio ok
            ia->>c: marcarEnviada()
            ia-->>resp: cartaRecebida()
        else falha no envio
            ia->>c: agendarRetentativa(24h)
        end
    end
```
