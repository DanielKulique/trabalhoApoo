# Realizar Acesso com Pulseira

## Diagrama de Comunicacao

```mermaid
flowchart LR
    aluno["aluno : Explorador"]
    ctrl["ctrl : ControladorAcesso"]
    id["id : IdentidadeDigital"]
    perfil["perfil : PerfilHeroi"]
    eq["eq : EquipamentoApoio"]

    aluno -- "1: aproximarPulseira(codigoNFC)" --> ctrl
    ctrl -- "2: validarAcesso(codigo)" --> id
    id -- "2.1: retorno identidade confirmada" --> ctrl
    ctrl -- "3: carregarPerfil(exploradorId)" --> perfil
    perfil -- "3.1: retorno dadosPerfil" --> ctrl
    ctrl -- "4: verificarDeficiencia()" --> ctrl
    ctrl -- "5: ativar()" --> eq
    eq -- "5.1: retorno equipamento configurado" --> ctrl
    ctrl -- "6: escolherAvatar()" --> aluno
    aluno -- "7: salvarAvatar()" --> ctrl
    ctrl -- "8: exibirMapaTesouro()" --> aluno
```
