# Diagrama de Classes

## Camada de Negocio

```plantuml
@startuml
abstract class Usuario {
    #String id
    #String nome
    #String email
    #String senha
    +login() boolean
    +logout() void
    +getId() String
    +getNome() String
}

class Aluno {
    -String avatar
    -Date dataNascimento
    -boolean possuiDeficiencia
    +personalizarAvatar(avatar String) void
    +visualizarMapa() MapaTesouro
    +consultarDiario() DiarioAluno
    +getEmblemas() List
}

class PerfilHeroi {
    -String nome
    -Date dataNascimento
    -String emailResponsavel
    -String avatar
    -boolean primeiroAcesso
    -boolean possuiDeficiencia
    +carregarPerfil() PerfilHeroi
    +salvarAvatar(avatar String) void
    +isPrimeiroAcesso() boolean
}

class Professor {
    -String registro
    -List turmas
    +criarAtividade(m Atividade) void
    +registrarEvolucao(e Aluno, nivel EscalaConquista) Avaliacao
    +visualizarDiario(e Aluno) DiarioAluno
    +gerenciarTurma(t Turma) void
    +aprovarCarta(c CartaProgresso) void
    +editarCarta(c CartaProgresso, conteudo String) void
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
    +consultarCarta(c CartaProgresso) String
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
    -String codigo
    -String turno
    -int anoLetivo
    -int maxAlunos
    +adicionarAluno(e Aluno) boolean
    +removerAluno(e Aluno) boolean
    +getAlunos() List
    +isCheio() boolean
}

class Atividade {
    -String id
    -String titulo
    -String tipo
    -Date dataInicio
    -Date dataFim
    -List turmasParticipantes
    +isAtiva() boolean
    +getDuracao() int
    +getTipo() String
    +vincularTurma(t Turma) void
}

class Avaliacao {
    -String id
    -Date dataRegistro
    -EscalaConquista nivel
    +registrar() void
    +gerarEmblema() Emblema
    +getNivel() EscalaConquista
}

enum EscalaConquista {
    LENDARIO
    MESTRE
    COMPETENTE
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

class DiarioAluno {
    -String id
    -Date periodoInicio
    -Date periodoFim
    +gerarLinhaDoTempo() List
    +getConquistas() List
    +exportar() String
}

class MapaTesouro {
    -List atividadesConcluidas
    -List atividadesProximas
    +exibirMapa() void
    +getAtividadeConcluida() List
    +getAtividadeFutura() List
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
    -EstadoCarta estado
    -boolean enviada
    +gerar(historico List) void
    +atualizarConteudo(conteudo String) void
    +marcarEnviada() void
    +agendarRetentativa(horas int) void
    +enviar(dest String) boolean
    +getConteudo() String
}

enum EstadoCarta {
    GERANDO
    GERADA
    EM_REVISAO
    EDITADA
    APROVADA
    ENVIANDO
    ENVIADA
    PENDENTE
    CANCELADA
    ERRO_PROCESSAMENTO
}

class "Sistema IA" as sistema_ia {
    +gerarCarta(e Aluno, ciclo Date) CartaProgresso
    +analisarHistorico(avaliacoes List) String
    +gerarMensagemIncentivo(e Aluno) String
    +exibirPrevia(c CartaProgresso) void
    +enviarEmail(c CartaProgresso) boolean
}

Usuario <|-- Aluno
Usuario <|-- Professor
Usuario <|-- Pedagogo
Usuario <|-- Responsavel
Aluno "1" *-- "1" PerfilHeroi : possui
Aluno "1" --> "1" IdentidadeDigital : possui
Aluno "0..1" --> "1" EquipamentoApoio : usa
Aluno "1" --> "1" DiarioAluno : tem
Aluno "0..*" --> "0..*" Emblema : coleciona
Aluno "1" --> "1" MapaTesouro : visualiza
Turma "1" o-- "1..10" Aluno : agrupa
Turma "0..*" -- "0..*" Atividade : participa de
Professor "1" --> "0..*" Turma : gerencia
Professor "1" --> "0..*" Avaliacao : registra
Pedagogo "1" --> "0..*" Turma : balanceia
Pedagogo "1" --> "1" PainelAnalitico : acessa
Avaliacao "1" --> "1" EscalaConquista : usa
Avaliacao "1" --> "1" Emblema : gera
Avaliacao "1" --> "1" Atividade : refere
DiarioAluno "1" --> "0..*" Avaliacao : consolida
sistema_ia "1" --> "0..*" CartaProgresso : gera
CartaProgresso "1" --> "1" Responsavel : enviada a
CartaProgresso "1" --> "1" EstadoCarta : possui
Responsavel "1" --> "1..*" Aluno : responsavel por
@enduml
```

## Camada de Apresentacao

```plantuml
@startuml
class TelaLogin {
    -Usuario usuario
    -IdentidadeDigital identidadeDigital
    +exibirTela() void
    +capturarCredencial() String
    +mostrarErro() void
}

class TelaMapaTesouro {
    -MapaTesouro mapaTesouro
    -Aluno aluno
    +exibirTela() void
    +renderizarMapa() void
}

class TelaPerfilHeroi {
    -Aluno aluno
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
    -DiarioAluno diarioAluno
    -Aluno aluno
    +exibirTela() void
    +exibirLinhaDoTempo() void
}

class TelaGerenciarAtividades {
    -Professor professor
    -Atividade atividade
    +exibirTela() void
    +salvarAtividade() void
}

class ControladorAcesso {
    +validarAcesso(codigo String) boolean
    +carregarPerfil(alunoId String) PerfilHeroi
    +ativarApoio(e Aluno) void
    +exibirMapaTesouro(e Aluno) void
}

class ControladorAvaliacao {
    +selecionarAlunoEAtividade() void
    +atribuirNivel(nivel EscalaConquista) Avaliacao
    +confirmarRegistro() void
}

TelaLogin ..> Usuario
TelaLogin ..> IdentidadeDigital
TelaLogin ..> ControladorAcesso
TelaMapaTesouro ..> MapaTesouro
TelaMapaTesouro ..> Aluno
TelaPerfilHeroi ..> Aluno
TelaPerfilHeroi ..> EquipamentoApoio
TelaPerfilHeroi ..> PerfilHeroi
TelaVisaoGuardiao ..> PainelAnalitico
TelaVisaoGuardiao ..> Pedagogo
TelaDiario ..> DiarioAluno
TelaDiario ..> Aluno
TelaDiario ..> ControladorAvaliacao
TelaGerenciarAtividades ..> Professor
TelaGerenciarAtividades ..> Atividade
@enduml
```

## Camada de Persistencia

```plantuml
@startuml
class AlunoDAO {
    +salvar() void
    +buscarPorId() Aluno
    +atualizar() void
    +deletar() void
    +buscarPorTurma() List
}

class AtividadeDAO {
    +salvar() void
    +buscarPorId() Atividade
    +atualizar() void
    +deletar() void
    +buscarAtivasPorPeriodo() List
}

class AvaliacaoDAO {
    +salvar() void
    +buscarPorId() Avaliacao
    +atualizar() void
    +deletar() void
    +buscarPorAlunoECiclo() List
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

class ServicoEmail {
    +enviar(destinatario String, assunto String, conteudo String) boolean
}

AlunoDAO ..> Aluno
AtividadeDAO ..> Atividade
AvaliacaoDAO ..> Avaliacao
TurmaDAO ..> Turma
CartaDAO ..> CartaProgresso
CartaDAO ..> ServicoEmail
@enduml
```
