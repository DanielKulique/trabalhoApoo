# Diagrama de Classes

## Camada de Negocio

```mermaid
classDiagram
    class Usuario {
        <<abstract>>
        #String id
        #String nome
        #String email
        #String senha
        +login() boolean
        +logout() void
        +getId() String
        +getNome() String
    }

    class Explorador {
        -String avatar
        -Date dataNascimento
        -boolean possuiDeficiencia
        +personalizarAvatar(avatar String) void
        +visualizarMapa() MapaTesouro
        +consultarDiario() DiarioExplorador
        +getEmblemas() List
    }

    class MestreJornada {
        -String registro
        -List turmas
        +criarMissao(m Missao) void
        +registrarEvolucao(e Explorador, nivel EscalaConquista) Avaliacao
        +visualizarDiario(e Explorador) DiarioExplorador
        +gerenciarTurma(t Turma) void
    }

    class Pedagogo {
        -String matricula
        +balancearTurma(t Turma) void
        +acessarVisaoGuardiao() PainelAnalitico
        +filtrarPorCiclo(inicio Date, fim Date) List
    }

    class Responsavel {
        -String telefone
        -List filhos
        +receberCarta(c CartaProgresso) void
    }

    class IdentidadeDigital {
        -String codigo
        -String tipoCredencial
        -boolean ativa
        +validarAcesso(codigo String) boolean
        +gerarCodigoResgate() String
        +enviarParaResponsavel(email String) void
    }

    class EquipamentoApoio {
        -boolean altoContraste
        -boolean feedbackAudio
        -String tamanhoFonte
        +ativar() void
        +configurar(tipo String) void
    }

    class Turma {
        -String id
        -int anoLetivo
        -int maxExploradores
        +adicionarExplorador(e Explorador) boolean
        +getExploradores() List
        +isCheio() boolean
    }

    class Missao {
        -String id
        -String titulo
        -String tipo
        -Date dataInicio
        -Date dataFim
        +isAtiva() boolean
        +getDuracao() int
        +getTipo() String
    }

    class Avaliacao {
        -String id
        -Date dataRegistro
        -EscalaConquista nivel
        +registrar() void
        +gerarEmblema() Emblema
        +getNivel() EscalaConquista
    }

    class EscalaConquista {
        <<enumeration>>
        LENDARIO
        EPICO
        HEROI
        AVENTUREIRO
        EM_TREINAMENTO
    }

    class Emblema {
        -String id
        -String titulo
        -String tipo
        -Date dataConquista
        +getTipo() String
        +getDescricao() String
    }

    class DiarioExplorador {
        -String id
        -Date periodoInicio
        -Date periodoFim
        +gerarLinhaDoTempo() List
        +getConquistas() List
        +exportar() String
    }

    class MapaTesouro {
        -List missoesConcluidas
        -List missoesProximas
        +exibirMapa() void
        +getMissaoConcluida() List
        +getMissaoFutura() List
    }

    class PainelAnalitico {
        -Date cicloInicio
        -Date cicloFim
        +filtrarPorCiclo(i Date, f Date) List
        +compararTurmas(t1 Turma, t2 Turma) Map
        +getMediaDesempenho(t Turma) double
    }

    class CartaProgresso {
        -String id
        -String conteudo
        -Date dataGeracao
        -boolean enviada
        +gerar(historico List) void
        +enviar(dest String) boolean
        +getConteudo() String
    }

    class SistemaIA {
        +gerarCarta(e Explorador, ciclo Date) CartaProgresso
        +analisarHistorico(avaliacoes List) String
        +gerarMensagemIncentivo(e Explorador) String
    }

    Usuario <|-- Explorador
    Usuario <|-- MestreJornada
    Usuario <|-- Pedagogo
    Usuario <|-- Responsavel
    Explorador "1" --> "1" IdentidadeDigital : possui
    Explorador "0..1" --> "1" EquipamentoApoio : usa
    Explorador "1" --> "1" DiarioExplorador : tem
    Explorador "0..*" --> "0..*" Emblema : coleciona
    Explorador "1" --> "1" MapaTesouro : visualiza
    Turma "1" o-- "1..10" Explorador : agrupa
    Turma "1" --> "0..*" Missao : contem
    MestreJornada "1" --> "0..*" Turma : gerencia
    MestreJornada "1" --> "0..*" Avaliacao : registra
    Pedagogo "1" --> "0..*" Turma : balanceia
    Pedagogo "1" --> "1" PainelAnalitico : acessa
    Avaliacao "1" --> "1" EscalaConquista : usa
    Avaliacao "1" --> "1" Emblema : gera
    Avaliacao "1" --> "1" Missao : refere
    DiarioExplorador "1" --> "0..*" Avaliacao : consolida
    SistemaIA "1" --> "0..*" CartaProgresso : gera
    CartaProgresso "1" --> "1" Responsavel : enviada a
    Responsavel "1" --> "1..*" Explorador : responsavel por
```

## Camada de Apresentacao

```mermaid
classDiagram
    class TelaLogin {
        -Usuario usuario
        -IdentidadeDigital identidadeDigital
        +exibirTela() void
        +capturarCredencial() String
        +mostrarErro() void
    }

    class TelaMapaTesouro {
        -MapaTesouro mapaTesouro
        -Explorador explorador
        +exibirTela() void
        +renderizarMapa() void
    }

    class TelaPerfilHeroi {
        -Explorador explorador
        -EquipamentoApoio equipamentoApoio
        +exibirTela() void
        +atualizarPerfil() void
    }

    class TelaVisaoGuardiao {
        -PainelAnalitico painelAnalitico
        -Pedagogo pedagogo
        +exibirTela() void
        +aplicarFiltro() void
    }

    class TelaDiario {
        -DiarioExplorador diarioExplorador
        -Explorador explorador
        +exibirTela() void
        +exibirLinhaDoTempo() void
    }

    class TelaGerenciarMissoes {
        -MestreJornada mestreJornada
        -Missao missao
        +exibirTela() void
        +salvarMissao() void
    }

    TelaLogin ..> Usuario
    TelaLogin ..> IdentidadeDigital
    TelaMapaTesouro ..> MapaTesouro
    TelaMapaTesouro ..> Explorador
    TelaPerfilHeroi ..> Explorador
    TelaPerfilHeroi ..> EquipamentoApoio
    TelaVisaoGuardiao ..> PainelAnalitico
    TelaVisaoGuardiao ..> Pedagogo
    TelaDiario ..> DiarioExplorador
    TelaDiario ..> Explorador
    TelaGerenciarMissoes ..> MestreJornada
    TelaGerenciarMissoes ..> Missao
```

## Camada de Persistencia

```mermaid
classDiagram
    class ExploradorDAO {
        +salvar() void
        +buscarPorId() Explorador
        +atualizar() void
        +deletar() void
        +buscarPorTurma() List
    }

    class MissaoDAO {
        +salvar() void
        +buscarPorId() Missao
        +atualizar() void
        +deletar() void
        +buscarAtivasPorPeriodo() List
    }

    class AvaliacaoDAO {
        +salvar() void
        +buscarPorId() Avaliacao
        +atualizar() void
        +deletar() void
        +buscarPorExploradorECiclo() List
    }

    class TurmaDAO {
        +salvar() void
        +buscarPorId() Turma
        +atualizar() void
        +deletar() void
        +buscarComVagas() List
    }

    class CartaDAO {
        +salvar() void
        +buscarPorId() CartaProgresso
        +atualizar() void
        +deletar() void
        +buscarPendentesEnvio() List
    }

    ExploradorDAO ..> Explorador
    MissaoDAO ..> Missao
    AvaliacaoDAO ..> Avaliacao
    TurmaDAO ..> Turma
    CartaDAO ..> CartaProgresso
```
