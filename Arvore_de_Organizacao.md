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

	A --> D[Telas]
	D --> D1[Adm.pdf]
	D --> D2[Fluxo_Aluno.pdf]
	D --> D3[Fluxo_Pedagogo.pdf]
	D --> D4[Fluxo_Professor.pdf]
	D --> D5[Fluxo_Responsavel.pdf]
	D --> D6[Revisao_Telas.md]
	D --> D7[TestePng]
	D7 --> D7a[Adm_Telas]
	D7a --> D7a1[Analise_Coerencia_Adm_Telas.md]
	D --> D8[Novas_Telas]
	D8 --> D8a[Analise_Coerencia_Novas_Telas.md]

	A --> E[Decisoes_Modelagem_Turma_Atividade.md]
```

