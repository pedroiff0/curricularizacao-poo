# Como escolher e entregar uma tarefa

Ninguém distribui tarefas: cada um escolhe a sua entre as issues abertas.

1. Abra as [issues](https://github.com/pedroiff0/curricularizacao-poo/issues) e escolha uma sem responsável.
2. Em **Assignees**, clique em **assign yourself**. Só depois comece a programar.
3. Crie a sua branch, programe e faça commits (detalhes em [Git e GitHub do zero](Git-e-GitHub-do-zero)):

   ```bash
   git switch main
   git pull
   git switch -c feat/seu-nome        # cria a branch e entra nela (só na primeira vez)
   # programe no Eclipse
   git add src/cavil/SuaClasse.java
   git commit -m "feat: descreva o que fez"
   git push -u origin HEAD
   ```

   Para trocar de branch depois: `git switch main` ou `git switch feat/seu-nome`. Para ver em qual você está: `git branch`.

4. Abra o PR para a `main` com `Refs #numero-da-issue` na descrição e deixe aberto.
5. O Pedro ou o professor revisa e faz o merge com **Create a merge commit**. A issue continua aberta para o professor verificar.

A branch é sua e registra o seu trabalho. A `main` é protegida para ninguém colocar nela código que não compila ou o trabalho inteiro de uma vez.

## Combinados

- Dúvida sobre o escopo do projeto? Comente na issue e marque o Pedro (`@pedroiff0`), que está à disposição para ajudar.
- Encontrou um problema ou algo que falta? Abra uma [issue nova](https://github.com/pedroiff0/curricularizacao-poo/issues/new/choose) pelo modelo Tarefa.
- As issues marcadas com **[Opcional]** (persistência com JDBC) não são obrigatórias para ninguém.
- Na issue você pode comentar, editar e criar subissues. Não feche a issue nem faça merge: todas as issues ficam abertas.
- O PR mexe só no que a issue pede. Precisa mudar a classe de outra pessoa? Comente na issue dela.
- Na revisão se confere: compila e está dentro da issue.
