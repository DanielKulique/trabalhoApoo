# Analise de Coerencia - Telas de Acesso e Administracao

## Telas analisadas

- `00_selecao_perfil.png`
- `01_login_aluno_qrcode.png`
- `02_login_administrativo.png`
- `03_recuperar_senha_administrativo.png`

## Relacao com a estrutura do projeto

| Tela | Interface observada | Estrutura relacionada | Coerencia |
|---|---|---|---|
| `00_selecao_perfil.png` | Escolha de perfil com Aluno, Professor, Pedagogo e Responsavel | Atores dos casos de uso; entrada geral do sistema | Alta |
| `01_login_aluno_qrcode.png` | Acesso do aluno por QR Code | `Aluno`, `IdentidadeDigital`, `Realizar Acesso`, `Validar Identidade Digital`, `ControladorAcesso` | Alta |
| `02_login_administrativo.png` | Login compartilhado por email e senha para Professor, Pedagogo e Responsavel | `Usuario`, `Professor`, `Pedagogo`, `Responsavel`, `TelaLogin` | Alta |
| `03_recuperar_senha_administrativo.png` | Recuperacao compartilhada por email e codigo | `Usuario`, `TelaLogin`, fluxo de recuperacao de credenciais | Alta |

## Pontos coerentes

### Tela inicial

A tela `00_selecao_perfil.png` apresenta claramente as quatro entradas principais:

- Aluno;
- Professor;
- Pedagogo;
- Responsavel.

Isso esta coerente com os atores principais dos diagramas de caso de uso e com a heranca de `Usuario` no diagrama de classes.

Fluxo esperado a partir dessa tela:

```text
Aluno -> 01_login_aluno_qrcode.png -> QR Code/NFC
Professor -> 02_login_administrativo.png -> email/senha
Pedagogo -> 02_login_administrativo.png -> email/senha
Responsavel -> 02_login_administrativo.png -> email/senha
```

### Login do aluno

A tela `01_login_aluno_qrcode.png` esta bem alinhada com o enunciado e com os diagramas UML.

O Aluno nao precisa digitar email e senha. Ele acessa por QR Code/NFC, coerente com:

- `IdentidadeDigital`;
- caso de uso `Realizar Acesso`;
- caso de uso `Validar Identidade Digital`;
- diagrama de sequencia `realizar_acesso_com_pulseira.md`.

Essa escolha tambem combina com a proposta de autonomia para criancas em fase de alfabetizacao ou com deficiencia intelectual.

### Identidade visual

As telas usam o Mapa do Tesouro como fundo, o que conversa com:

- `MapaTesouro`;
- `TelaMapaTesouro`;
- modulo de atividade;
- ideia de jornada gamificada.

Visualmente, isso ajuda a manter a narrativa do sistema.

### Login compartilhado de usuarios administrativos

Professor, Pedagogo e Responsavel podem usar a mesma interface de login e recuperacao de senha.

Apos autenticar o email e a senha, o sistema identifica o tipo de usuario e encaminha para a area correspondente:

```text
Professor -> area de turmas, atividades e avaliacoes
Pedagogo -> Visao do Guardiao, balanceamento e analises
Responsavel -> consulta da Carta de Progresso
```

Essa decisao e coerente com a classe abstrata `Usuario`, pois Professor, Pedagogo e Responsavel compartilham atributos de autenticacao como email e senha.

## Pontos tratados por documentacao

### 1. Texto visivel do login administrativo deve ser interpretado como generico

A tela foi renomeada para `02_login_administrativo.png`, o que esta coerente com o fluxo compartilhado. Agora, a interface visivel tambem deve evitar sugerir que apenas professores podem entrar por ela.

Tratamento no relatorio:

- Na interface visivel ao usuario, preferir `Login` ou `Login Administrativo`.
- Apos o login, o sistema identifica o perfil e redireciona automaticamente.

Isso evita a impressao de que apenas professores podem usar essa interface.

### 2. Redirecionamento apos login documentado

O projeto diferencia os caminhos apos autenticacao:

- Professor gerencia atividades, avaliacoes e pode cadastrar aluno.
- Pedagogo balanceia turmas, consulta analises e pode cadastrar Professor.
- Responsavel consulta a Carta de Progresso.

Como a tela de login e compartilhada, o sistema precisa identificar o tipo de usuario autenticado e encaminhar para sua tela correta.

Tratamento no relatorio:

- Documentar esse redirecionamento no fluxo de login administrativo.
- Manter uma unica tela de login para Professor, Pedagogo e Responsavel.

Exemplo:

```text
Login Administrativo
Email
Senha

Tipo detectado apos login:
- Professor -> area do professor
- Pedagogo -> Visao do Guardiao
- Responsavel -> Carta de Progresso
```

### 3. Recuperacao de senha apresentada como compartilhada

A tela `03_recuperar_senha_administrativo.png` recupera credenciais por email e codigo.

Isso faz sentido para todos os usuarios que usam email/senha:

- Professor;
- Pedagogo;
- Responsavel.

Tratamento no relatorio: deixar claro no texto explicativo que a recuperacao e para Professor/Pedagogo/Responsavel.

O Aluno continua fora desse fluxo principal, porque acessa por QR Code/NFC.

### 4. Estado de erro no login do aluno

O fluxo UML preve erro quando o QR Code/NFC e invalido.

Como nao sera criada nova tela, o relatorio descreve o estado esperado:

```text
Codigo invalido.
Procure o Professor.
```

Esse estado esta no caso de uso `Acessar Sistema` e no diagrama de atividades.

### 5. Indicacao de acessibilidade no acesso

O UML possui:

- `Ativar Equipamento de Apoio`;
- `Aplicar Interface Acessivel`;
- alto contraste;
- feedback por audio.

As telas de login nao mostram controle ou indicacao de acessibilidade.

Tratamento no relatorio:

- Incluir um botao discreto de audio;
- Incluir alternancia para alto contraste;
- Exibir feedback sonoro/visual apos leitura do QR Code.

## Impacto nos diagramas UML

As telas atuais confirmam que o projeto deve manter dois tipos de acesso:

1. **Acesso do Aluno**
   - QR Code/NFC;
   - `IdentidadeDigital`;
   - sem email/senha.

2. **Acesso administrativo**
   - email e senha;
   - usado por Professor, Pedagogo e Responsavel;
   - redirecionado automaticamente conforme o perfil autenticado.

O diagrama de classes ja possui `Usuario`, `Aluno`, `Professor`, `Pedagogo`, `Responsavel`, `TelaLogin` e `IdentidadeDigital`, entao a estrutura esta adequada.

Porem, o modulo pessoal pode ficar mais claro se separar conceitualmente:

- `Realizar Acesso com Identidade Digital`, para Aluno;
- `Realizar Login Administrativo`, compartilhado por Professor, Pedagogo e Responsavel.

## Conclusao

As telas em PNG estao visualmente mais claras e coerentes com a proposta gamificada. O ponto mais forte e o acesso do aluno por QR Code, que combina muito bem com a `IdentidadeDigital`.

Os principais ajustes de coerencia sao:

- manter o texto visivel como "Login" ou "Login Administrativo";
- documentar o redirecionamento automatico por perfil apos login;
- deixar recuperacao de senha como fluxo compartilhado de usuarios com email/senha;
- representar erro de QR Code invalido;
- incluir indicacoes de acessibilidade.
