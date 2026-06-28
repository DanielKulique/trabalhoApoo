# Sistema Gamificado de Atividades - Projeto APOO

Este repositório contém os modelos UML em Markdown + Mermaid para o projeto APOO.

## Estrutura

- `diagramas/Visao_de_Caso_de_Uso/Caso_de_Uso`: diagramas de casos de uso por modulo e cenarios.
- `diagramas/Visao_de_Caso_de_Uso/Comunicacao`: diagrama de comunicacao.
- `diagramas/Visao_de_Caso_de_Uso/Sequencia`: diagramas de sequencia.
- `diagramas/Visao_de_Projeto/Classe`: diagrama de classes em camadas.
- `diagramas/Visao_de_Projeto/Atividades`: diagramas de atividades.
- `diagramas/Visao_de_Projeto/Estado`: diagramas de estado.

## Dependencias

### 1) VS Code
Instale o Visual Studio Code:
- https://code.visualstudio.com/

### 2) Extensao Mermaid recomendada
No VS Code, instale a extensao oficial:
- `mermaidchart.vscode-mermaid-chart`

Opcional (se desejar usar o preview nativo do Markdown do VS Code):
- Ativar `"markdown.mermaid.enabled": true` em `.vscode/settings.json`.

## Como abrir e usar no VS Code

1. Abra a pasta do projeto no VS Code.
2. Abra qualquer arquivo `.md` dentro de `diagramas/`.
3. Use `Ctrl+Shift+V` para abrir o Markdown Preview.
4. Para abrir Preview ao lado: `Ctrl+K V`.

## Como gerar a estrutura novamente (PowerShell)

Existe um script utilitario para criar a estrutura base:

```powershell
.\criar_estrutura_modelos.ps1
```

## Fluxo recomendado de trabalho

1. Edite um arquivo de modulo em `diagramas/Visao_de_Caso_de_Uso/Caso_de_Uso/`.
2. Valide no preview Mermaid.
3. Commit das alteracoes.

## Git - uso rapido

```powershell
git status
git add .
git commit -m "feat: atualiza diagramas UML"
```

## Observacoes

- Prefira IDs sem acentos nos nos Mermaid para melhor compatibilidade.
- Mantenha um diagrama por secao (`##`) para facilitar manutencao.
