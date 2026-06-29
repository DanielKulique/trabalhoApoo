# Classe Avaliacao

## Diagrama de Atividades - Operacao registrar

```plantuml
@startuml
start

|Professor|
:selecionar aluno e atividade;
:escolher nivel;

|Avaliacao|
:receber dados;
if (dados validos?) then (sim)
    :persistir avaliacao;
    if (nivel >= COMPETENTE?) then (sim)
        |Emblema|
        :gerar emblema;
        :associar ao Aluno;

        |DiarioAluno|
        :adicionar conquista;
        :atualizar linha do tempo;
        stop
    else (nao)
        |DiarioAluno|
        :registrar pendencia;
        stop
    endif
else (nao)
    stop
endif

@enduml
```

