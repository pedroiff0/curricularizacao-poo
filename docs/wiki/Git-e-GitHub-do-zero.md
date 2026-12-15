# Git e GitHub do zero

## O que é cada coisa

| Termo | O que é |
| --- | --- |
| Git | programa no seu computador que guarda o histórico do código |
| GitHub | site que guarda uma cópia do repositório e onde a turma se encontra |
| repositório | a pasta do projeto, com todo o histórico |
| clone | a sua cópia local do repositório |
| commit | uma "foto" das suas mudanças, com autor, data e mensagem |
| branch | uma linha de trabalho separada, para não quebrar a dos outros |
| `main` | a branch principal, que sempre deve compilar |
| push | envia seus commits para o GitHub |
| pull | traz os commits do GitHub para o seu computador |
| pull request (PR) | pedido para juntar a sua branch na `main`, com revisão |
| merge | a junção em si |
| conflito | duas pessoas mudaram o mesmo trecho e o Git pede que alguém decida |

## Preparar o computador (uma vez)

1. Crie uma conta em <https://github.com> e mande seu usuário para quem administra o repositório.
2. Aceite o convite (chega por e-mail e em <https://github.com/notifications>).
3. Instale o Git: no Windows, <https://git-scm.com/download/win> com as opções padrão; no Linux Debian/Ubuntu, `sudo apt install git`.
4. No terminal (no Windows, o "Git Bash"), identifique-se com o mesmo e-mail da conta do GitHub. Sem isso o commit não conta para você.

```bash
git config --global user.name "Seu Nome"
git config --global user.email "email-da-sua-conta-do-github"
```

5. Clone o projeto. No primeiro push, o Windows abre o navegador para você entrar na conta; no Linux, o Git pede usuário e um token no lugar da senha (`Settings > Developer settings > Personal access tokens`, permissão `repo`).

```bash
git clone https://github.com/pedroiff0/curricularizacao-poo.git
cd curricularizacao-poo
```

## O ciclo de cada tarefa

Antes: escolha a issue e atribua a você ([Como trabalhar](Como-trabalhar)).

```bash
git switch main
git pull
git switch -c feat/nome-curto
```

Programe no Eclipse. Depois:

```bash
git status
git add src/cavil/SuaClasse.java
git commit -m "feat: cria a classe Socorro"
git push -u origin HEAD
```

No site do GitHub, clique em **Compare & pull request**, escreva `Refs #numero` na descrição (não use `Closes`: a issue fica aberta) e peça revisão.

Mensagens de commit: comece com `feat:` (novidade), `fix:` (correção) ou `docs:` (documentação) e diga o que mudou.

## Trazer a `main` para a sua branch

Se a `main` andou enquanto você trabalhava:

```bash
git switch main
git pull
git switch feat/nome-curto
git merge main
```

## Resolver um conflito

O Git marca o arquivo assim:

```
<<<<<<< HEAD
o que está na sua branch
=======
o que veio da main
>>>>>>> main
```

Abra o arquivo, deixe o código correto, apague as três linhas de marcação, confira se compila e finalize:

```bash
git add src/cavil/Arquivo.java
git commit
```

Na dúvida, desista da junção com `git merge --abort` e peça ajuda.

## Erros comuns

**Fiz commit na `main` sem querer** (ainda sem push): leve o commit para uma branch nova e volte a `main` ao estado do GitHub.

```bash
git switch -c feat/nome-curto
git branch -f main origin/main
```

**O push foi recusado:** alguém enviou algo antes na mesma branch. Rode `git pull` e depois `git push`. Não use `--force`.

**Meu commit aparece sem a minha foto:** o `user.email` é diferente do e-mail da conta. Corrija antes dos próximos commits.

**Quero descartar o que fiz num arquivo:** `git restore src/cavil/Arquivo.java` (apaga as mudanças sem volta).
