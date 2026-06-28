# Realizar Acesso com Pulseira

## Diagrama de Sequencia - Acessar Sistema

```mermaid
sequenceDiagram
    participant aluno as "aluno : Explorador"
    participant ctrl as "ctrl : ControladorAcesso"
    participant id as "id : IdentidadeDigital"
    participant perfil as "perfil : PerfilHeroi"
    participant eq as "eq : EquipamentoApoio"

    aluno->>ctrl: aproximarPulseira(codigoNFC)
    ctrl->>id: validarAcesso(codigo)
    id-->>ctrl: acessoValido

    alt codigo valido
        ctrl->>perfil: carregarPerfil()
        perfil-->>ctrl: dadosPerfil
        ctrl->>ctrl: verificarDeficiencia()
        opt possuiDeficiencia
            ctrl->>eq: ativar()
            eq-->>ctrl: apoioAtivado
        end
        alt primeiroAcesso
            ctrl-->>aluno: exibirTelaEscolhaAvatar()
            aluno->>ctrl: informarAvatar()
            ctrl->>perfil: salvarAvatar()
            perfil-->>ctrl: avatarSalvo
        else acesso recorrente
            ctrl->>ctrl: manterAvatarAtual()
        end
        ctrl->>ctrl: carregarTelaInicial()
        ctrl-->>aluno: exibirMapaTesouro()
    else codigo invalido
        ctrl-->>aluno: exibirErroCodigoInvalido()
    end
```
