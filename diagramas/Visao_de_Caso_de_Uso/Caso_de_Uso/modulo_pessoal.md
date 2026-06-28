# Modulo Pessoal

## Diagrama de Caso de Uso

```plantuml
@startuml
left to right direction

actor "Explorador" as explorador
actor "Mestre da Jornada" as mestre

rectangle "Sistema Gamificado de Atividades - Modulo Pessoal" as sistema {
    usecase "Cadastrar Aluno" as uc_cad_aluno
    usecase "Cadastrar Professor" as uc_cad_prof
    usecase "Consultar Avatar" as uc_avatar
    usecase "Personalizar Perfil" as uc_perfil
    usecase "Realizar Acesso" as uc_acesso
    usecase "Realizar Login" as uc_login
}

mestre --> uc_cad_aluno
mestre --> uc_cad_prof
explorador --> uc_avatar
explorador --> uc_perfil
explorador --> uc_acesso
explorador --> uc_login

@enduml
```

