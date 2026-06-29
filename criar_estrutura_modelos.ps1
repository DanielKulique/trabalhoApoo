$ErrorActionPreference = "Stop"

$projectRoot = $PSScriptRoot
$diagramasRoot = Join-Path $projectRoot "diagramas"

$directories = @(
	"Visao_de_Caso_de_Uso",
	"Visao_de_Caso_de_Uso/Caso_de_Uso",
	"Visao_de_Caso_de_Uso/Comunicacao",
	"Visao_de_Caso_de_Uso/Sequencia",
	"Visao_de_Projeto",
	"Visao_de_Projeto/Atividades",
	"Visao_de_Projeto/Classe",
	"Visao_de_Projeto/Estado"
)

$files = @(
	"Visao_de_Caso_de_Uso/Caso_de_Uso/Modulo_Acessibilidade.md",
	"Visao_de_Caso_de_Uso/Caso_de_Uso/Modulo_Avaliacao.md",
	"Visao_de_Caso_de_Uso/Caso_de_Uso/Modulo_Evolucao.md",
	"Visao_de_Caso_de_Uso/Caso_de_Uso/Modulo_Atividade.md",
	"Visao_de_Caso_de_Uso/Caso_de_Uso/Modulo_Pessoal.md",
	"Visao_de_Caso_de_Uso/Caso_de_Uso/Modulo_Turma.md",
	"Visao_de_Caso_de_Uso/Comunicacao/Realizar_Acesso_Com_Pulseira.md",
	"Visao_de_Caso_de_Uso/Sequencia/Avaliar_Aluno.md",
	"Visao_de_Caso_de_Uso/Sequencia/Gerar_Carta_De_Progresso.md",
	"Visao_de_Caso_de_Uso/Sequencia/Realizar_Acesso_Com_Pulseira.md",
	"Visao_de_Projeto/Atividades/Classe_Avaliacao.md",
	"Visao_de_Projeto/Atividades/Validar_Credenciais_Da_Classe_Login.md",
	"Visao_de_Projeto/Classe/Diagrama_De_Classes.md",
	"Visao_de_Projeto/Estado/Avaliacao.md",
	"Visao_de_Projeto/Estado/Atividade.md"
)

foreach ($directory in $directories) {
	$fullDirectory = Join-Path $diagramasRoot $directory
	New-Item -ItemType Directory -Path $fullDirectory -Force | Out-Null
}

foreach ($file in $files) {
	$fullFile = Join-Path $diagramasRoot $file
	New-Item -ItemType File -Path $fullFile -Force | Out-Null
}

$arvoreFile = Join-Path $projectRoot "Arvore_de_Organizacao.md"
$arvoreContent = @"
# Arvore de Organizacao dos Modelos

```mermaid
graph TD
	A[Diagramas]

	A --> B[Visao_de_Caso_de_Uso]
	B --> B1[Caso_de_Uso]
	B1 --> B1a[Modulo_Acessibilidade.md]
	B1 --> B1b[Modulo_Avaliacao.md]
	B1 --> B1c[Modulo_Evolucao.md]
	B1 --> B1d[Modulo_Atividade.md]
	B1 --> B1e[Modulo_Pessoal.md]
	B1 --> B1f[Modulo_Turma.md]

	B --> B2[Comunicacao]
	B2 --> B2a[Realizar_Acesso_Com_Pulseira.md]

	B --> B3[Sequencia]
	B3 --> B3a[Avaliar_Aluno.md]
	B3 --> B3b[Gerar_Carta_De_Progresso.md]
	B3 --> B3c[Realizar_Acesso_Com_Pulseira.md]

	A --> C[Visao_de_Projeto]
	C --> C1[Atividades]
	C1 --> C1a[Classe_Avaliacao.md]
	C1 --> C1b[Validar_Credenciais_Da_Classe_Login.md]

	C --> C2[Classe]
	C2 --> C2a[Diagrama_De_Classes.md]

	C --> C3[Estado]
	C3 --> C3a[Avaliacao.md]
	C3 --> C3b[Atividade.md]
```
"@

Set-Content -Path $arvoreFile -Value $arvoreContent -Encoding UTF8

Write-Host "Estrutura criada com sucesso em: $projectRoot"
