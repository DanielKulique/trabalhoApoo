# Decisao de Modelagem: Turma, Turno e Atividade

## Mudanca aplicada

O projeto passou a separar claramente dois conceitos:

- **Turma**: grupo de alunos, com codigo, turno e ano letivo.
- **Atividade**: tarefa realizada pelas turmas, como Artes, Pintura ou Marcenaria.

Antes, podia parecer que uma turma era a propria atividade, por exemplo "Turma Artes". Agora, a turma representa o grupo de alunos, e a atividade representa o que esse grupo faz.

## Motivo

O enunciado diz que as equipes de exploracao, ou turmas, sao formadas por grupos de no maximo dez alunos, balanceados pelo Pedagogo, e que essa composicao pode variar de um ano para o outro.

Isso indica que a turma precisa controlar:

- o grupo de alunos;
- o limite maximo de 10;
- o turno;
- o ano letivo;
- o balanceamento feito pelo Pedagogo.

Ja as atividades, como Artes ou Marcenaria, devem ser tratadas como atividades que podem ser aplicadas a uma ou mais turmas.

## Exemplo

```text
Turma 001 - Manha
Ano letivo: 2026
Alunos: 8/10

Turma 001 - Tarde
Ano letivo: 2026
Alunos: 9/10
```

A atividade `Artes` pode ser vinculada a uma turma:

```text
Atividade: Artes
Turmas participantes:
- Turma 001 - Manha
```

Ou a mais de uma turma:

```text
Atividade: Artes
Turmas participantes:
- Turma 001 - Manha
- Turma 001 - Tarde
```

## Impacto no diagrama de classes

A classe `Turma` recebeu atributos para representar melhor a composicao:

```text
codigo
turno
anoLetivo
maxAlunos
```

A classe `Atividade` recebeu uma lista de turmas participantes:

```text
turmasParticipantes
```

A associacao entre `Turma` e `Atividade` passou a ser muitos-para-muitos:

```plantuml
Turma "0..*" -- "0..*" Atividade : participa de
```

Isso significa que:

- uma turma pode participar de varias atividades;
- uma atividade pode ser aplicada a varias turmas.

## Impacto nos casos de uso

### Modulo Turma

O caso `Gerenciar Turma` agora inclui a definicao de turno e ano letivo.

Isso permite cadastrar, por exemplo:

```text
Turma 001 - Manha - 2026
Turma 001 - Tarde - 2026
```

### Modulo Atividade

O caso `Criar Atividade` agora inclui `Selecionar Turmas Participantes`.

Assim, ao criar uma atividade, o Professor define:

- titulo da atividade;
- duracao;
- turmas participantes.

## Impacto nas telas

A tela de turmas deve exibir turmas por codigo, turno e ano letivo:

```text
Turma 001 - Manha    8/10 alunos
Turma 001 - Tarde    9/10 alunos
```

A tela de criar atividade deve permitir selecionar uma ou mais turmas:

```text
Atividade: Artes

[x] Turma 001 - Manha
[x] Turma 001 - Tarde
[ ] Turma 002 - Manha
```

### Tela Nivel de Turma

O Pedagogo deve conseguir verificar o nivel geral das turmas em uma tela propria, chamada **Nivel de Turma**.

O nivel da turma deve usar o mesmo ranqueamento aplicado aos alunos:

- Lendario;
- Mestre;
- Competente;
- Em Treinamento.

Esse nivel representa uma consolidacao do desempenho dos alunos da turma. Portanto, a avaliacao exibida para a turma deve ser derivada dos niveis individuais dos alunos no periodo/ciclo selecionado.

Essa tela apresenta uma tabela com:

- ID/codigo da turma;
- nome da turma;
- avaliacao/nivel geral da turma;
- botao de editar turma.

Exemplo:

```text
Nivel de Turma

ID   Nome        Avaliacao        Editar Turma
01   Turma 001   Lendario         [editar]
02   Turma 002   Mestre           [editar]
03   Turma 003   Em Treinamento   [editar]
```

O botao **Editar Turma** deve levar para uma nova tela de balanceamento da turma selecionada.

### Tela Balancear Turma

A tela **Balancear Turma** deve mostrar todos os alunos da turma selecionada e seus respectivos niveis.

Ela tambem deve permitir que o Pedagogo ajuste:

- o periodo/turno do aluno;
- a turma do aluno.

Exemplo:

```text
Balancear Turma
Turma 001 - Manha

Aluno       Nivel       Alterar Periodo   Alterar Turma
Ana Silva   Lendario    Manha             001
Bruno       Lendario    Tarde             001
Lia         Lendario    Tarde             001
```

Quando o Pedagogo altera o periodo ou a turma de um aluno, o sistema deve validar:

- se a turma de destino ainda possui vaga;
- se o limite de 10 alunos nao foi ultrapassado;
- se a nova composicao continua adequada para o balanceamento pedagogico.

Essa decisao reforca que o balanceamento acontece sobre os **alunos dentro das turmas**, e nao sobre as atividades.

## Conclusao

Essa separacao deixa o projeto mais correto porque evita confundir "turma" com "atividade". Turmas organizam alunos; atividades organizam o que os alunos fazem.
