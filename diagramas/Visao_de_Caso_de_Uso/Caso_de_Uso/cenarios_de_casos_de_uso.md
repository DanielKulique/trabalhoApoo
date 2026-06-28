# Cenarios de Casos de Uso

## Cenario 1 - Acessar Sistema

| Campo | Descricao |
|---|---|
| Nome | Acessar Sistema |
| Ator principal | Explorador |
| Atores secundarios | Mestre da Jornada |
| Pre-condicao | Explorador possui IdentidadeDigital ativa |
| Pos-condicao | Explorador autenticado e com tela inicial carregada |
| Relacionamentos UML | include Ativar Equipamento de Apoio; extend Personalizar Avatar |

### Fluxo principal
1. Explorador aproxima pulseira NFC ou QR Code.
2. Sistema valida a IdentidadeDigital.
3. Sistema aplica verificacao de acessibilidade.
4. Sistema inclui Ativar Equipamento de Apoio.
5. Sistema carrega PerfilHeroi e abre o MapaTesouro.

### Fluxo alternativo
1. Se for primeiro acesso, o sistema executa o extend Personalizar Avatar.
2. Explorador escolhe avatar e confirma salvamento.
3. Sistema retorna para a tela inicial.

### Fluxo de excecao
1. Codigo da pulseira invalido.
2. Sistema exibe erro de autenticacao.
3. Sistema aciona Mestre da Jornada para suporte.

## Cenario 2 - Registrar Evolucao do Poder

| Campo | Descricao |
|---|---|
| Nome | Registrar Evolucao do Poder |
| Ator principal | Mestre da Jornada |
| Atores secundarios | Explorador |
| Pre-condicao | Missao vinculada ao Explorador existe no ciclo atual |
| Pos-condicao | Avaliacao registrada no DiarioExplorador |
| Relacionamentos UML | include Atribuir Selo de Prestigio; extend Gerar Alerta de Atencao |

### Fluxo principal
1. Mestre da Jornada seleciona Explorador e Missao.
2. Sistema valida prazo da Missao.
3. Mestre da Jornada informa nivel de EscalaConquista.
4. Sistema registra Avaliacao.
5. Sistema inclui Atribuir Selo de Prestigio quando nivel suficiente.
6. Sistema confirma o registro.

### Fluxo alternativo
1. Se nivel for EM_TREINAMENTO, sistema executa extend Gerar Alerta de Atencao.
2. DiarioExplorador recebe pendencia e orientacao de acompanhamento.

### Fluxo de excecao
1. Missao fora do prazo.
2. Sistema bloqueia avaliacao e informa o Mestre da Jornada.

## Cenario 3 - Acessar Visao do Guardiao

| Campo | Descricao |
|---|---|
| Nome | Acessar Visao do Guardiao |
| Ator principal | Pedagogo |
| Atores secundarios | SistemaIA |
| Pre-condicao | Pedagogo autenticado no sistema |
| Pos-condicao | PainelAnalitico exibido com filtro aplicado |
| Relacionamentos UML | include Filtrar Evolucao por Ciclos |

### Fluxo principal
1. Pedagogo abre a Visao do Guardiao.
2. Sistema inclui Filtrar Evolucao por Ciclos.
3. Sistema apresenta indicadores no PainelAnalitico.

### Fluxo alternativo
1. Alternativo A: Pedagogo troca ciclo de analise e sistema recalcula indicadores.
2. Alternativo B: Pedagogo compara duas Turmas lado a lado.

### Fluxo de excecao
1. Nenhum dado para o ciclo selecionado.
2. Sistema exibe aviso e sugere outro ciclo.

## Cenario 4 - Manter Perfil do Heroi

| Campo | Descricao |
|---|---|
| Nome | Manter Perfil do Heroi |
| Ator principal | Mestre da Jornada ou Pedagogo |
| Atores secundarios | Responsavel |
| Pre-condicao | Usuario com permissao de gestao cadastral |
| Pos-condicao | PerfilHeroi criado ou atualizado com dados validos |
| Relacionamentos UML | extend Ativar Equipamento de Apoio |

### Fluxo principal
1. Mestre da Jornada ou Pedagogo abre manutencao do perfil.
2. Sistema recebe dados cadastrais do Explorador e Responsavel.
3. Sistema valida campos obrigatorios.
4. Sistema salva PerfilHeroi.

### Fluxo alternativo
1. Em modo de edicao, usuario altera dados existentes.
2. Se houver deficiencia declarada, sistema executa extend Ativar Equipamento de Apoio.

### Fluxo de excecao
1. Email do Responsavel invalido.
2. Sistema bloqueia cadastro e solicita correcao.

## Cenario 5 - Gerar Carta de Progresso

| Campo | Descricao |
|---|---|
| Nome | Gerar Carta de Progresso |
| Ator principal | SistemaIA |
| Atores secundarios | Mestre da Jornada, Responsavel |
| Pre-condicao | Fim de ciclo detectado e historico disponivel |
| Pos-condicao | CartaProgresso gerada e enviada ou pendente de retentativa |
| Relacionamentos UML | include Enviar Carta aos Responsaveis; extend Gerar Mensagem de Incentivo |

### Fluxo principal
1. SistemaIA detecta fim do ciclo.
2. SistemaIA consolida historico do Explorador.
3. SistemaIA gera CartaProgresso.
4. SistemaIA inclui Enviar Carta aos Responsaveis.
5. Sistema registra status de entrega.

### Fluxo alternativo
1. Mestre da Jornada revisa e edita a carta antes do envio.
2. SistemaIA atualiza conteudo e envia versao aprovada.

### Fluxo de excecao
1. Falha no envio da carta.
2. Sistema agenda retentativa em 24h.
3. Apos 3 falhas, sistema cancela envio e notifica o Mestre da Jornada.
