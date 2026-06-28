# Validar Credenciais Classe Login

## Diagrama de Atividades - Caso de Uso Acessar Sistema

```plantuml
@startuml
start

|Explorador|
:aproximar pulseira NFC ou QR;

|Sistema|
:ler e decodificar codigo;
if (codigo valido?) then (sim)
  :carregar Perfil do Heroi;
  if (possui deficiencia?) then (sim)
    :ativar EquipamentoApoio;
  else (nao)
    :manter configuracao padrao;
  endif

  :preparar tela inicial;

  |Explorador|
  if (primeiro acesso?) then (sim)
    :escolher avatar;
    |Sistema|
    :salvar avatar;
  endif

  |Explorador|
  :visualizar Mapa do Tesouro;
  stop
else (nao)
  :exibir mensagem de erro;
  |Mestre da Jornada|
  :verificar e entregar nova pulseira;
  stop
endif

@enduml
```

