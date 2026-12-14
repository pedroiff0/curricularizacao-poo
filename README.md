# curricularizacao-poo

Modelo de classes em Java do domínio da Cavil (coleta de leite). Atividade de Curricularização da Extensão, Programação Orientada a Objetos I.

**Entrega: 23/12/2026.** A nota é individual, pelas contribuições efetivas de cada um no histórico de commits.

## Objetivo

Passar da modelagem de dados (DER) para a orientada a objetos: classes com atributos, construtores, métodos, relacionamentos, encapsulamento e exceções, com herança e polimorfismo só onde fizer sentido. A persistência com JDBC e DAO é opcional.

## Classes

Pessoa, Cooperado, Carreteiro, EmpresaTerceirizada, Linha, PontoDeColeta, Coleta, Analise, JustificativaNaoColeta, Socorro, Advertencia, PeriodoPagamento, Contracheque e ContrachequeColeta. Detalhes em [Domínio e modelo de dados](https://github.com/pedroiff0/curricularizacao-poo/wiki/Modelo-de-dados).

## Modelo de classes no Modelio

Responsável: **Pedro Rocha** ([issue #1](https://github.com/pedroiff0/curricularizacao-poo/issues/1)). Ele entrega o esqueleto das classes e, no fim, o diagrama em `docs/`.

## Como contribuir

1. Escolha uma [issue](https://github.com/pedroiff0/curricularizacao-poo/issues) sem responsável e atribua a você.
2. Crie a sua branch (`feat/seu-nome`) e faça commits pequenos.
3. Abra o PR para a `main` com `Closes #N` e deixe aberto.
4. O Pedro ou o professor revisa, faz o merge e, com isso, a issue fecha.

Na issue você pode comentar, editar e criar subissues. **Não feche a issue** nem faça merge. A `main` é protegida e sempre deve compilar.

Nunca usou Git? Leia [Git e GitHub do zero](https://github.com/pedroiff0/curricularizacao-poo/wiki/Git-e-GitHub-do-zero).

## Executar

Ainda não há classe com `main`. Com o projeto importado no Eclipse, ou pelo terminal, depois que houver código em `src/`:

```bash
javac -d bin $(find src -name '*.java')
```

## Integrantes

Cada aluno acrescenta a própria linha no seu PR.

| Nome | GitHub |
| --- | --- |
| Pedro Rocha | pedroiff0 |

## Passo a passo no Eclipse

### Uma vez só

1. Aceite o convite do repositório no GitHub.
2. Em `Window > Preferences > Git > Configuration`, preencha `user.name` e `user.email` (o mesmo e-mail da conta do GitHub, senão o commit não conta para você).
3. Crie um token no GitHub (`Settings > Developer settings > Personal access tokens`). O push não aceita a senha da conta.
4. `File > Import > Git > Projects from Git > Clone URI` e cole `https://github.com/pedroiff0/curricularizacao-poo.git`.

### Em cada tarefa

1. `Team > Switch To > main`, depois `Team > Pull`.
2. `Team > Switch To > New Branch`: `feat/seu-nome`.
3. Programe só no que a sua issue pede e faça commits pequenos (`Team > Commit`).
4. `Team > Push Branch`.
5. No site do GitHub, abra o PR para a `main`. Pare no PR aberto: o merge é do Pedro ou do professor.

## Se preferir o terminal

O Eclipse fica só para programar.

```bash
# uma vez
git config --global user.name "Seu Nome"
git config --global user.email "email-da-sua-conta-do-github"
git clone https://github.com/pedroiff0/curricularizacao-poo.git
```

No Eclipse: `File > Import > General > Existing Projects into Workspace` e escolha a pasta clonada.

```bash
# em cada tarefa
git switch main
git pull
git switch -c feat/seu-nome
# programe no Eclipse
git status
git add src/caminho/DaSuaClasse.java
git commit -m "feat: descreva o que fez"
git push -u origin HEAD
```

Depois abra o PR no site do GitHub e deixe aberto: o merge é do Pedro ou do professor.
