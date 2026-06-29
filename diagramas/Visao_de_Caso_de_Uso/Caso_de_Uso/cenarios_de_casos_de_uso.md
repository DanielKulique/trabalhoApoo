# Cenarios de Casos de Uso

## Cenario 1 - Acessar Sistema

| Campo | Descricao |
|---|---|
| **Nome** | Acessar Sistema |
| **Ator Principal** | Aluno |
| **Atores Secundarios** | Nenhum |
| **Pre-condicao** | O Aluno possui uma pulseira fisica com Identidade Digital ativa. |
| **Pos-condicao** | Aluno autenticado, interface configurada e carregada no Mapa do Tesouro. |
| **Relacionamentos UML** | `<<include>>` Ativar Equipamento de Apoio; `<<extend>>` Personalizar Avatar. |

### Fluxo Principal
1. O Aluno aproxima a pulseira com tecnologia NFC ou QR Code do dispositivo.
2. O sistema le o codigo e valida a Identidade Digital do aluno.
3. O sistema verifica as necessidades especiais no cadastro e inclui o caso de uso `Ativar Equipamento de Apoio`.
4. O sistema aplica o layout personalizado, como alto contraste ou audio.
5. O sistema carrega o Perfil do Heroi e abre a interface do Mapa do Tesouro.

### Fluxo Alternativo - Primeiro Acesso
1. No passo 3, o sistema detecta que e o primeiro acesso do Aluno e aciona a extensao `Personalizar Avatar`.
2. O Aluno escolhe sua personagem no catalogo e confirma.
3. O sistema guarda a escolha e prossegue para o passo 5 do fluxo principal.

### Fluxo de Excecao
1. No passo 2, a leitura falha ou o codigo da pulseira e invalido.
2. O sistema emite alerta sonoro discreto e exibe mensagem de erro orientativa.
3. O acesso e bloqueado e o sistema orienta o aluno a procurar o Professor.

---

## Cenario 2 - Consultar Diario

| Campo | Descricao |
|---|---|
| **Nome** | Consultar Diario |
| **Ator Principal** | Professor ou Pedagogo |
| **Atores Secundarios** | Nenhum |
| **Pre-condicao** | Usuario autenticado e com turma vinculada sob sua responsabilidade. |
| **Pos-condicao** | Diario do Aluno apresentado na linha do tempo com historico disponivel. |
| **Relacionamentos UML** | `<<extend>>` Atribuir Nivel Semanal; `<<extend>>` Consultar Atividade Realizada. |

### Fluxo Principal
1. O usuario acessa a listagem da turma e seleciona o Aluno pretendido.
2. O sistema pesquisa as informacoes consolidadas no banco de dados.
3. O sistema gera o Diario do Aluno e exibe a linha do tempo visual de conquistas.

### Fluxo Alternativo A - Professor avalia a semana
1. Na tela do diario, o Professor decide fechar o ciclo e aciona `Atribuir Nivel Semanal`.
2. O Professor seleciona o desempenho geral obtido na Escala de Conquista: Lendario, Mestre, Competente ou Em Treinamento.
3. O sistema registra o nivel e atualiza o historico do aluno.

### Fluxo Alternativo B - Navegar para a atividade
1. Na linha do tempo, o usuario decide detalhar uma entrega especifica e aciona `Consultar Atividade Realizada`.
2. O sistema abre a interface de entrega do aluno, permitindo alterar nivel alcancado e adicionar observacoes.

### Fluxo de Excecao
1. No passo 2, o sistema identifica que nao ha registro de atividade para o aluno no periodo selecionado.
2. O sistema exibe a mensagem "Este Aluno ainda nao iniciou a sua jornada neste ciclo".
3. A tela do diario e carregada vazia com botao para regressar a lista da turma.

---

## Cenario 3 - Consultar Analise Estatistica

| Campo | Descricao |
|---|---|
| **Nome** | Consultar Analise Estatistica |
| **Ator Principal** | Pedagogo |
| **Atores Secundarios** | Nenhum |
| **Pre-condicao** | Pedagogo autenticado no sistema. |
| **Pos-condicao** | Painel Analitico renderizado com indicadores de evolucao por ciclo. |
| **Relacionamentos UML** | `<<include>>` Filtrar por Periodo. |

### Fluxo Principal
1. O Pedagogo acessa a interface Visao do Guardiao.
2. O sistema inclui o caso de uso `Filtrar por Periodo` para delimitar o escopo dos dados.
3. O sistema processa os dados de evolucao de todas as turmas.
4. O Painel Analitico e renderizado com graficos estatisticos de desempenho coletivo.

### Fluxo Alternativo - Comparacao de turmas
1. No passo 4, o Pedagogo seleciona a opcao "Comparar Turmas".
2. O Pedagogo seleciona duas turmas distintas do ano letivo corrente.
3. O sistema redesenha os graficos com os dados estatisticos lado a lado.

### Fluxo de Excecao
1. No passo 3, o banco de dados falha ou retorna dados inconsistentes sobre o ciclo avaliado.
2. O sistema exibe o aviso "Indicadores indisponiveis para este periodo".
3. O painel bloqueia os graficos e oferece opcao para exportar relatorio bruto de contingencia.

---

## Cenario 4 - Cadastrar Perfil

| Campo | Descricao |
|---|---|
| **Nome** | Cadastrar Perfil |
| **Ator Principal** | Professor ou Pedagogo |
| **Atores Secundarios** | Responsavel |
| **Pre-condicao** | Usuario com permissoes administrativas de escrita. |
| **Pos-condicao** | Perfil do Heroi salvo com sucesso e codigo de resgate disparado. |
| **Relacionamentos UML** | `<<extend>>` Ativar Equipamento de Apoio. |

### Fluxo Principal
1. O usuario abre o formulario de cadastro de alunos.
2. O usuario preenche os dados essenciais: nome, data de nascimento e e-mail dos responsaveis.
3. O sistema valida a consistencia de todos os campos obrigatorios.
4. O sistema grava o Perfil do Heroi no banco de dados.
5. O sistema gera uma chave unica e envia o codigo de resgate para o e-mail do Responsavel.

### Fluxo Alternativo - Declaracao de deficiencia
1. No passo 2, o usuario ativa a opcao "Precisa de Equipamento de Apoio".
2. O sistema aciona a extensao `Ativar Equipamento de Apoio`.
3. O formulario abre campos adicionais para definir audio-descricao ou alto contraste.
4. O usuario escolhe as configuracoes de acessibilidade e o fluxo retorna ao passo 3.

### Fluxo de Excecao
1. No passo 3, a validacao detecta e-mail invalido ou em branco.
2. O sistema realca o campo com erro e bloqueia o botao de salvar.
3. O processo fica interrompido ate que o usuario insira e-mail valido para o Responsavel.

---

## Cenario 5 - Gerar Carta de Progresso

| Campo | Descricao |
|---|---|
| **Nome** | Gerar Carta de Progresso |
| **Ator Principal** | Sistema IA |
| **Atores Secundarios** | Professor; Responsavel |
| **Pre-condicao** | Fim de ciclo semanal ou mensal com historico de evolucao disponivel. |
| **Pos-condicao** | Carta gerada por IA, aprovada e disponibilizada ao Responsavel. |
| **Relacionamentos UML** | `<<include>>` Consultar Diario; `<<extend>>` Consultar Carta de Progresso. |

### Fluxo Principal
1. O motor de agendamento do sistema detecta o fim do ciclo.
2. O Sistema IA recolhe o historico de emblemas e escalas de conquista de um Aluno.
3. O Sistema IA analisa os dados consolidados, por exemplo: "3 selos de marcenaria e desempenho Mestre".
4. O Sistema IA redige automaticamente um texto personalizado com tom acolhedor.
5. O sistema exibe a previa da carta ao Professor para revisao.
6. O Professor aprova a carta.
7. O sistema envia a Carta de Progresso ao Responsavel e a disponibiliza para consulta.

### Fluxo Alternativo - Aluno sem atividades no ciclo
1. No passo 2, o Sistema IA identifica que o aluno esteve ausente ou nao possui registros de evolucao no ciclo.
2. O Sistema IA usa um modelo de acolhimento e suporte emocional.
3. A carta incentiva o retorno do aluno as atividades no proximo ciclo e o fluxo segue para o passo 5.

### Fluxo Alternativo - Professor edita a previa
1. No passo 5, o Professor identifica necessidade de ajuste no texto.
2. O Professor solicita edicao da carta e atualiza o conteudo.
3. O sistema guarda a versao editada e retorna ao passo 6 do fluxo principal.

### Fluxo de Excecao - Falha na IA
1. No passo 3, o motor de inteligencia artificial falha ao processar os dados ou perde conexao.
2. O sistema interrompe a escrita, registra log de falha de IA e altera o estado da carta para "Erro de Processamento".
3. O sistema agenda nova tentativa automatica de geracao em segundo plano para 2 horas depois.

### Fluxo de Excecao - Falha no envio
1. No passo 7, o servico de e-mail falha ao enviar a carta ao Responsavel.
2. O sistema marca a carta como "Pendente" e agenda retentativa automatica em 24 horas.
3. Apos tres tentativas sem sucesso, o sistema cancela o envio e notifica o Professor.
