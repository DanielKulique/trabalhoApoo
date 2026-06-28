# Validar Credenciais Classe Login

## Diagrama de Atividades - Caso de Uso Acessar Sistema

```mermaid
flowchart TD
	inicio([inicio])
	fim_erro([fim])
	fim_sucesso([fim])

	subgraph lane_explorador["Explorador"]
		ex1[aproximar pulseira NFC ou QR]
		ex2{primeiro acesso?}
		ex3[escolher avatar]
		ex4[visualizar Mapa do Tesouro]
	end

	subgraph lane_sistema["Sistema"]
		s1[ler e decodificar codigo]
		s2{codigo valido?}
		s3[carregar Perfil do Heroi]
		s4{possui deficiencia?}
		s5[ativar EquipamentoApoio]
		s6[manter configuracao padrao]
		s7[preparar tela inicial]
		s8[salvar avatar]
		s9[exibir mensagem de erro]
	end

	subgraph lane_mestre["Mestre da Jornada"]
		m1[verificar e entregar nova pulseira]
	end

	inicio --> ex1 --> s1 --> s2
	s2 -- invalido --> s9 --> m1 --> fim_erro
	s2 -- valido --> s3 --> s4
	s4 -- sim --> s5 --> s7
	s4 -- nao --> s6 --> s7
	s7 --> ex2
	ex2 -- sim --> ex3 --> s8 --> ex4 --> fim_sucesso
	ex2 -- nao --> ex4 --> fim_sucesso
```
