# Realizar Acesso com Pulseira

## Diagrama de Comunicacao

```plantuml
@startuml

left to right direction

actor "aluno : Aluno" as aluno
object "ctrl : ControladorAcesso" as ctrl
object "id : IdentidadeDigital" as id
object "perfil : PerfilHeroi" as perfil
object "eq : EquipamentoApoio" as eq
object "mapa : MapaTesouro" as mapa

aluno --> ctrl : 1. aproximarPulseira(codigoNFC)
ctrl --> id : 1.1 validarAcesso(codigo)
id --> ctrl : 1.2 acessoValido
ctrl --> perfil : 1.3 carregarPerfil(alunoId)
perfil --> ctrl : 1.4 dadosPerfil
ctrl --> eq : 1.5 [possuiDeficiencia] ativar()
eq --> ctrl : 1.6 apoioAtivado
ctrl --> perfil : 1.7 [primeiroAcesso] salvarAvatar(avatar)
ctrl --> mapa : 1.8 carregarMapa()
mapa --> aluno : 1.9 exibirMapaTesouro()

@enduml
```

