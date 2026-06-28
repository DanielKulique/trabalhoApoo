# Avaliar Aluno

## Diagrama de Sequencia - Registrar Evolucao do Poder

```mermaid
sequenceDiagram
    participant prof as "prof : MestreJornada"
    participant ctrl as "ctrl : ControladorAvaliacao"
    participant m as "m : Missao"
    participant a as "a : Avaliacao"
    participant e as "e : Emblema"
    participant d as "d : DiarioExplorador"

    prof->>ctrl: selecionarExploradorEMissao()
    ctrl->>m: verificarPrazo()
    m-->>ctrl: prazoValido

    alt missao dentro do prazo
        ctrl-->>prof: exibirEscalaConquista()
        prof->>ctrl: atribuirNivel(nivel)
        ctrl->>a: registrar()
        a->>a: validarDados()
        a-->>ctrl: avaliacaoRegistrada
        alt nivel maior ou igual AVENTUREIRO
            ctrl->>e: gerarEmblema()
            e-->>ctrl: emblemaGerado
            ctrl->>d: adicionarConquista()
            d-->>ctrl: diarioAtualizado
        else nivel EM_TREINAMENTO
            ctrl->>d: registrarPendencia()
            d-->>ctrl: pendenciaRegistrada
            ctrl-->>prof: sugerirAcompanhamento()
        end
        ctrl-->>prof: confirmarRegistro()
    else missao fora do prazo
        ctrl-->>prof: exibirErroPrazoEncerrado()
    end
```
