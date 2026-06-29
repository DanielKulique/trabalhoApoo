# Sistema Gamificado de Atividades - Projeto APOO

Este repositório contém os modelos UML em Markdown + PlantUML para o projeto APOO.

## Estrutura

- `diagramas/Visao_de_Caso_de_Uso/Caso_de_Uso`: diagramas de casos de uso por modulo e cenarios.
- `diagramas/Visao_de_Caso_de_Uso/Comunicacao`: diagrama de comunicacao.
- `diagramas/Visao_de_Caso_de_Uso/Sequencia`: diagramas de sequencia.
- `diagramas/Visao_de_Projeto/Classe`: diagrama de classes em camadas.
- `diagramas/Visao_de_Projeto/Atividades`: diagramas de atividades.
- `diagramas/Visao_de_Projeto/Estado`: diagramas de estado.
- `diagramas/telas`: prototipos de telas por perfil e revisao de aderencia aos casos de uso.
- `diagramas/decisoes_modelagem_turma_atividade.md`: explicacao da separacao entre turmas, turnos e atividades.

## Dependencias

### 1) VS Code
Instale o Visual Studio Code:
- https://code.visualstudio.com/

### 2) Extensao PlantUML recomendada
No VS Code, instale uma extensao compativel com PlantUML, por exemplo:
- `jebbs.plantuml`

Tambem e necessario ter Java instalado para renderizar os diagramas PlantUML localmente.

## Como abrir e usar no VS Code

1. Abra a pasta do projeto no VS Code.
2. Abra qualquer arquivo `.md` dentro de `diagramas/`.
3. Abra o preview da extensao PlantUML para renderizar o bloco `plantuml`.
4. Use o Markdown Preview apenas para ler o texto de apoio dos arquivos.

## Como gerar a estrutura novamente (PowerShell)

Existe um script utilitario para criar a estrutura base:

```powershell
.\criar_estrutura_modelos.ps1
```

## Fluxo recomendado de trabalho

1. Edite um arquivo de modulo em `diagramas/Visao_de_Caso_de_Uso/Caso_de_Uso/`.
2. Valide no preview PlantUML.
3. Commit das alteracoes.

## Git - uso rapido

```powershell
git status
git add .
git commit -m "feat: atualiza diagramas UML"
```

## Observacoes

- Prefira IDs sem acentos nos elementos PlantUML para melhor compatibilidade.
- Mantenha um diagrama por secao (`##`) para facilitar manutencao.
