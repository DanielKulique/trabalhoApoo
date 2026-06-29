# Revisao das Telas

## Arquivos verificados

- `adm.pdf`
- `FLUXO ALUNO.pdf`
- `FLUXO PEDAGOGO.pdf`
- `FLUXO PROFESSOR.pdf`
- `FLUXO RESPONSAVEL.pdf`
- `testePng/adm_telas/*.png`
- `testePng/adm_telas/analise_coerencia_adm_telas.md`
- `novas_telas/**/*.{png,jpg}`
- `novas_telas/analise_coerencia_novas_telas.md`

## Cobertura atual

| Perfil | Telas/fluxos identificados | Casos de uso atendidos |
|---|---|---|
| Administracao/acesso | Escolha de perfil, leitura de QR Code, login e recuperacao de senha | Realizar Acesso; Validar Identidade Digital |
| Aluno | Mapa, atividades liberadas, detalhe de atividade, conquistas, diario e perfil/avatar | Consultar Mapa; Consultar Atividade; Realizar Atividade; Concluir Atividade; Consultar Conquistas; Consultar Diario; Personalizar Avatar |
| Professor | Turmas, alunos, cadastro de turma, cadastro de atividade, mapa da turma, avaliar atividade, diario, cadastro de aluno | Consultar Turma; Gerenciar Turma; Criar Atividade; Definir Duracao; Consultar Diario; Consultar Atividade Realizada; Atribuir Nivel Semanal; Alterar Nivel Alcancado; Adicionar Observacoes; Cadastrar Perfil |
| Pedagogo | Turmas, alunos, professores, responsaveis, cadastros e visao de desempenho | Consultar Turma; Balancear Turma; Cadastrar Perfil; Consultar Analise Estatistica |
| Responsavel | Consulta da Carta de Progresso | Consultar Carta de Progresso |

## Pontos alinhados com o enunciado

- O aluno possui Mapa do Tesouro, atividades liberadas, atividades finalizadas, conquistas e diario.
- O professor consegue gerenciar turmas, criar atividades, cadastrar alunos e avaliar entregas.
- O pedagogo possui visao administrativa ampla sobre turmas, alunos, professores e responsaveis.
- O responsavel possui uma tela dedicada para ler a Carta de Progresso.
- As turmas exibem limite de alunos, coerente com o requisito de ate 10 alunos por turma.
- Professor, Pedagogo e Responsavel podem usar a mesma interface de login/recuperacao de senha, com redirecionamento automatico conforme o perfil autenticado.

## Pontos tratados por documentacao

1. Tela de acesso por pulseira/QR Code
   - O fluxo de entrada existe visualmente, mas deve deixar mais explicito que o QR/NFC valida a Identidade Digital do Aluno.
   - O relatorio deve indicar o estado de erro para codigo invalido e a orientacao para procurar o Professor.

2. Acessibilidade
   - As telas atuais nao mostram claramente alto contraste, feedback por audio ou configuracao de Equipamento de Apoio.
   - O comportamento fica documentado nos casos de uso e nas variantes acessiveis das telas do Aluno.

3. Carta de Progresso
   - A tela do Responsavel cobre a consulta da carta, mas nao mostra lista/historico de cartas nem selecao do filho.
   - O relatorio deve justificar que a tela disponivel representa a consulta da carta gerada no ciclo.

4. Revisao da carta pelo Professor
   - O UML atualizado preve que o Professor revisa/aprova a carta antes do envio.
   - O relatorio deve justificar a revisao/aprovacao como etapa interna coberta pelo cenario e pelo diagrama de sequencia.

5. Visao do Guardiao
   - O fluxo do Pedagogo possui tabelas e desempenho, mas o painel analitico poderia ficar mais explicito.
   - O relatorio deve explicar que filtros por periodo/ciclo e comparacao entre turmas sao comportamentos previstos no caso de uso `Consultar Analise Estatistica`.

6. Nomenclatura
   - Alguns textos dos PDFs aparecem com pequenas falhas de exportacao/OCR, como letras faltando em "Aluno", "Professor" e botoes.
   - Como as telas nao serao refeitas, o relatorio deve priorizar a nomenclatura correta no texto explicativo.

7. Login compartilhado
   - A interface de login/recuperacao pode ser a mesma para Professor, Pedagogo e Responsavel.
   - O relatorio deve documentar que o sistema identifica o tipo de usuario apos autenticar e encaminha para sua tela correspondente.

## Conclusao

As telas atuais cobrem a maior parte dos fluxos principais do sistema. Nas telas PNG de acesso, a selecao de perfil, o acesso do Aluno por QR Code e o login compartilhado para usuarios com email/senha estao bem representados. As principais lacunas em relacao aos diagramas UML revisados estao em acessibilidade, estado de erro para QR Code invalido, revisao/aprovacao da Carta de Progresso e painel analitico do Pedagogo com filtro por periodo.

Para as telas de acesso em PNG, a analise detalhada esta em `testePng/adm_telas/analise_coerencia_adm_telas.md`.

Para o conjunto atualizado de telas, a analise detalhada esta em `novas_telas/analise_coerencia_novas_telas.md`.
