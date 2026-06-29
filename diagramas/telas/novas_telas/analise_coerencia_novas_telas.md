# Analise de Coerencia - Novas Telas

## Objetivo

Esta analise verifica se as telas em `diagramas/telas/novas_telas` estao coerentes com a estrutura atual do projeto:

- atores dos casos de uso;
- decisao de separacao entre Turma, Turno e Atividade;
- login compartilhado de usuarios administrativos;
- fluxo do Aluno por QR Code/NFC;
- permissao do Pedagogo e do Professor.

## Padrao de nomes aplicado

Os arquivos foram renomeados para indicar:

- ordem aproximada do fluxo;
- perfil responsavel pela tela;
- finalidade da tela.

Exemplos:

```text
00_selecao_perfil.png
01_login_aluno_qrcode.png
02_login_administrativo.png
01_pedagogo_nivel_turma.jpg
04_pedagogo_editar_turma.png
08_professor_cadastrar_atividade.png
```

Isso substitui nomes genericos como `alunos cadastrados-4.jpg`, `Diario do aluno-5.png` e `Group 10.png`.

## Acesso e Administracao

| Tela | Coerencia | Observacao |
|---|---|---|
| `adm_telas/00_selecao_perfil.png` | Alta | Apresenta Aluno, Professor, Pedagogo e Responsavel. |
| `adm_telas/01_login_aluno_qrcode.png` | Alta | Coerente com `IdentidadeDigital` e acesso por QR Code/NFC. |
| `adm_telas/02_login_administrativo.png` | Alta | Deve servir para Professor, Pedagogo e Responsavel. |
| `adm_telas/03_recuperar_senha_administrativo.png` | Alta | Coerente com usuarios que possuem email e senha. |

O sistema deve identificar o tipo de usuario apos o login administrativo e redirecionar:

```text
Professor -> turmas, atividades e avaliacoes
Pedagogo -> Visao do Guardiao, nivel de turma e balanceamento
Responsavel -> Carta de Progresso
```

## Aluno

| Tela | Caso de uso relacionado | Coerencia |
|---|---|---|
| `telas_aluno/01_aluno_mapa_atividades.png` | Consultar Mapa | Alta |
| `telas_aluno/01_aluno_mapa_atividades_acessivel.png` | Consultar Mapa; Aplicar Interface Acessivel | Alta |
| `telas_aluno/02_aluno_detalhar_atividade.png` | Consultar Atividade; Realizar Atividade | Alta |
| `telas_aluno/02_aluno_detalhar_atividade_com_mapa.png` | Consultar Atividade; Realizar Atividade | Alta |
| `telas_aluno/03_aluno_conquistas.png` | Consultar Conquistas | Alta |
| `telas_aluno/03_aluno_conquistas_acessivel.png` | Consultar Conquistas; Aplicar Interface Acessivel | Alta |
| `telas_aluno/04_aluno_diario.png` | Consultar Diario | Alta |
| `telas_aluno/04_aluno_diario_acessivel.png` | Consultar Diario; Aplicar Interface Acessivel | Alta |
| `telas_aluno/05_aluno_perfil_avatar.png` | Personalizar Avatar | Alta |
| `telas_aluno/05_aluno_perfil_avatar_acessivel.png` | Personalizar Avatar; Aplicar Interface Acessivel | Alta |

As variantes com sufixo `_acessivel` estao coerentes com o modulo de acessibilidade, pois indicam controles/feedback visual ou sonoro.

## Professor

| Tela | Caso de uso relacionado | Coerencia |
|---|---|---|
| `telas_professor/01_professor_listar_turmas.png` | Consultar Turma | Alta |
| `telas_professor/02_professor_consultar_turma_mapa.png` | Consultar Turma; Consultar Mapa | Alta |
| `telas_professor/03_professor_cadastrar_turma.png` | Gerenciar Turma | Media |
| `telas_professor/04_professor_adicionar_aluno_turma.png` | Incluir Aluno | Alta |
| `telas_professor/05_professor_listar_alunos.png` | Cadastrar/Consultar Aluno | Alta |
| `telas_professor/06_professor_cadastrar_aluno.png` | Cadastrar Aluno | Alta |
| `telas_professor/07_professor_editar_aluno.png` | Atualizar Perfil do Aluno | Alta |
| `telas_professor/08_professor_cadastrar_atividade.png` | Criar Atividade | Alta |
| `telas_professor/09_professor_editar_atividades.png` | Editar Atividade | Alta |
| `telas_professor/10_professor_avaliar_atividade.png` | Alterar Nivel Alcancado; Adicionar Observacoes | Alta |
| `telas_professor/10_professor_avaliar_atividade_detalhe.png` | Alterar Nivel Alcancado; Adicionar Observacoes | Alta |
| `telas_professor/11_professor_diario_aluno.png` | Consultar Diario; Atribuir Nivel Semanal | Alta |

Observacao: como foi decidido que o Pedagogo tambem pode gerenciar/balancear turmas, a tela de cadastro de turma do Professor deve ser entendida como uma permissao compartilhada apenas se isso for mantido no caso de uso. Caso contrario, ela deve ser movida para o fluxo do Pedagogo.

## Pedagogo

| Tela | Caso de uso relacionado | Coerencia |
|---|---|---|
| `tela_pedagogo/01_pedagogo_nivel_turma.jpg` | Consultar Analise Estatistica; Consultar Turma | Alta |
| `tela_pedagogo/02_pedagogo_consultar_turma_mapa.jpg` | Consultar Turma | Alta |
| `tela_pedagogo/03_pedagogo_cadastrar_turma.jpg` | Gerenciar Turma | Alta |
| `tela_pedagogo/04_pedagogo_editar_turma.png` | Gerenciar Turma; Balancear Turma | Alta |
| `tela_pedagogo/05_pedagogo_listar_alunos.jpg` | Consultar/Cadastrar Aluno | Alta |
| `tela_pedagogo/06_pedagogo_cadastrar_aluno.jpg` | Cadastrar Aluno | Alta |
| `tela_pedagogo/07_pedagogo_editar_aluno.jpg` | Atualizar Perfil do Aluno | Alta |
| `tela_pedagogo/08_pedagogo_listar_professores.jpg` | Cadastrar Professor | Alta |
| `tela_pedagogo/09_pedagogo_cadastrar_professor.jpg` | Cadastrar Professor | Alta |
| `tela_pedagogo/10_pedagogo_editar_professor.jpg` | Atualizar Professor | Alta |
| `tela_pedagogo/11_pedagogo_listar_responsaveis.jpg` | Gerenciar Responsavel | Alta |
| `tela_pedagogo/12_pedagogo_cadastrar_responsavel.jpg` | Cadastrar Responsavel | Alta |
| `tela_pedagogo/13_pedagogo_editar_responsavel.jpg` | Atualizar Responsavel | Alta |
| `tela_pedagogo/14_pedagogo_diario_aluno.jpg` | Consultar Diario | Alta |
| `tela_pedagogo/15_pedagogo_consultar_atividade_realizada.jpg` | Consultar Atividade Realizada | Alta |

O fluxo de Pedagogo ficou coerente com a decisao de modelagem:

```text
Nivel de Turma -> Editar Turma -> Balancear Turma
```

A tela `04_pedagogo_editar_turma.png` representa o ponto intermediario com acao de balanceamento. Como nao sera criada uma tela separada para a tabela de balanceamento, o relatorio deve justificar que os detalhes de alunos, niveis, alteracao de periodo e alteracao de turma ficam cobertos pelos casos de uso, cenarios e diagrama de classes.

## Responsavel

| Tela | Caso de uso relacionado | Coerencia |
|---|---|---|
| `responsavel/01_responsavel_consultar_carta_progresso.png` | Consultar Carta de Progresso | Alta |

A tela esta coerente com a geracao de Carta de Progresso por IA e com o acesso do Responsavel apos login administrativo.

## Pontos de atencao

1. **Tela especifica de Balancear Turma**
   - A decisao de modelagem descreve uma tela com alunos, nivel, alterar periodo e alterar turma.
   - Nas imagens renomeadas, ha a tela `04_pedagogo_editar_turma.png` com botao de balanceamento, mas nao foi encontrada uma imagem separada da tabela de balanceamento.

2. **Nomenclatura dos arquivos**
   - As telas foram padronizadas para o ator Professor.
   - A pasta `telas_professor` foi mantida porque ja representa o perfil correto.

3. **Turma x Atividade**
   - As telas de atividade estao separadas das telas de turma.
   - Isso esta coerente com a decisao `decisoes_modelagem_turma_atividade.md`.

4. **ID interno**
   - As telas devem exibir codigo visivel, como `Turma 001`.
   - IDs internos de banco/sistema nao precisam aparecer para o usuario.

## Conclusao

As novas telas estao mais coerentes com a estrutura do projeto do que os PDFs anteriores. A maior melhoria foi separar melhor os fluxos por perfil e deixar o Pedagogo com telas proprias de nivel de turma, cadastros administrativos e edicao de turma.

O principal ponto de atencao e a ausencia de uma tela especifica de balanceamento. Essa ausencia deve ser tratada no relatorio como uma decisao de escopo de interface, sem prejudicar a modelagem funcional do balanceamento.
