# Modulo Pessoal

## Diagrama de Caso de Uso

```plantuml
@startuml
left to right direction

actor "Aluno" as aluno
actor "Professor" as professor
actor "Pedagogo" as pedagogo
actor "Responsavel" as responsavel

rectangle "Sistema Gamificado de Atividades - Modulo Pessoal" as sistema {
    usecase "Cadastrar Aluno" as uc_cad_aluno
    usecase "Cadastrar Professor" as uc_cad_professor
    usecase "Consultar Avatar" as uc_avatar
    usecase "Personalizar Avatar" as uc_personalizar_avatar
    usecase "Realizar Acesso\ncom Identidade Digital" as uc_acesso
    usecase "Realizar Login\nAdministrativo" as uc_login_admin
    usecase "Recuperar Senha" as uc_recuperar_senha
    usecase "Identificar Perfil\ndo Usuario" as uc_identificar_perfil
    usecase "Validar Identidade Digital" as uc_validar_identidade
}

professor --> uc_cad_aluno
professor --> uc_login_admin
pedagogo --> uc_cad_aluno
pedagogo --> uc_cad_professor
pedagogo --> uc_login_admin
responsavel --> uc_login_admin
aluno --> uc_avatar
aluno --> uc_personalizar_avatar
aluno --> uc_acesso

uc_acesso .> uc_validar_identidade : <<include>>
uc_login_admin .> uc_identificar_perfil : <<include>>
uc_recuperar_senha .> uc_login_admin : <<extend>>
uc_personalizar_avatar .> uc_acesso : <<extend>>

@enduml
```

