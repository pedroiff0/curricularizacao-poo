# curricularizacao-poo

Modelo de classes em Java do domínio da Cavil (coleta de leite), a partir do DER do projeto. Atividade de Curricularização da Extensão, Programação Orientada a Objetos I.

**Entrega: 23/12/2026.** A nota é individual, pelas contribuições efetivas de cada um no histórico de commits.

## Regras

- Ninguém distribui tarefas: escolha uma [issue](https://github.com/pedroiff0/curricularizacao-poo/issues) livre e atribua a você antes de programar.
- Uma issue aberta por pessoa de cada vez.
- A `main` sempre compila e só recebe código por pull request (PR).
- O PR fecha uma issue sua (`Closes #N`) e mexe só no que ela pede. Fora disso, é recusado.
- Todo PR precisa da aprovação do @pedroiff0 ou do professor antes do merge.
- Não suba documentos da Cavil nem dados de pessoas: o repositório é público.

Nunca usou Git? Leia [Git e GitHub do zero](https://github.com/pedroiff0/curricularizacao-poo/wiki/Git-e-GitHub-do-zero).

## Pronto significa

- Compila.
- Atributos privados, com construtor que valida.
- Situações inválidas lançam exceção.
- Relacionamentos por objeto, não por `id`.

## Passo a passo no Eclipse

### Uma vez só

1. Aceite o convite do repositório no GitHub.
2. Em `Window > Preferences > Git > Configuration`, preencha `user.name` e `user.email` (o mesmo e-mail da conta do GitHub, senão o commit não conta para você).
3. Crie um token no GitHub (`Settings > Developer settings > Personal access tokens`). O push não aceita a senha da conta.
4. `File > Import > Git > Projects from Git > Clone URI` e cole `https://github.com/pedroiff0/curricularizacao-poo.git`.

### Em cada tarefa

1. `Team > Switch To > main`, depois `Team > Pull`.
2. `Team > Switch To > New Branch`: `feat/nome-da-classe`.
3. Programe só nas suas classes e faça commits pequenos (`Team > Commit`).
4. `Team > Push Branch`.
5. No site do GitHub, abra o PR para a `main`. Depois da aprovação, faça o merge com **Create a merge commit**.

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
git switch -c feat/nome-da-classe
# programe no Eclipse
git status
git add src/caminho/DaSuaClasse.java
git commit -m "feat: descreva o que fez"
git push -u origin HEAD
```

Depois abra o PR no site do GitHub.
