# Classe Avaliacao

## Diagrama de Atividades - Operacao registrar

```plantuml
@startuml
start

|Mestre da Jornada|
:selecionar explorador e missao;
:escolher nivel;

|Avaliacao|
:receber dados;
if (dados validos?) then (sim)
    :persistir avaliacao;
    if (nivel >= AVENTUREIRO?) then (sim)
        |Emblema|
        :gerar emblema;
        :associar ao Explorador;

        |DiarioExplorador|
        :adicionar conquista;
        :atualizar linha do tempo;
        stop
    else (nao)
        |DiarioExplorador|
        :registrar pendencia;
        stop
    endif
else (nao)
    stop
endif

@enduml
```

