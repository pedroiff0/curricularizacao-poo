# Diagrama de classes no Modelio

O diagrama de classes é entrega obrigatória e é responsabilidade do Pedro Rocha (issue #1). Não precisa desenhar à mão: o módulo **Java Designer** do Modelio gera o código a partir do modelo e atualiza o modelo a partir do código.

## Preparar (uma vez)

1. Instale o Modelio 5.4 (open source) e abra ou crie o projeto.
2. Em `Configuration > Modules...`, adicione o **Java Designer**. Se ele não aparecer, procure em `Configuration > Modules catalog...`.
3. Nos parâmetros do Java Designer, ajuste:
   - **Generation mode:** `Release`, que gera código limpo, sem anotações do Modelio.
   - **Code generation path:** a pasta `src` do seu clone.
   - **Accessor generation:** `Never`. Getters e setters são escritos no código, só onde fazem sentido.

## Do modelo para o código (no começo)

Quem faz o modelo cria as classes para a turma implementar.

1. Crie um diagrama de classes com as classes, os atributos e as associações da página [Domínio e modelo de dados](Modelo-de-dados).
2. Clique com o botão direito no pacote e escolha `Java Designer > Generate`. Os arquivos `.java` aparecem em `src/`.
3. No Eclipse, atualize o projeto (F5), confira se compila e abra o PR.

## Do código para o modelo (no fim)

Quando as classes estiverem implementadas, o diagrama precisa mostrar o que foi feito.

1. Atualize a `main` (`git pull`).
2. Clique com o botão direito no pacote e escolha `Java Designer > Update model from sources if necessary`. Num projeto do Modelio novo, use `Reverse Java application from sources` e aponte para `src/`.
3. Use `Java Designer > Create/Update auto-diagrams` e ajuste a disposição das caixas à mão.
4. Exporte o diagrama como imagem para `docs/diagrama-de-classes.png` e abra o PR.

Se a atualização falhar, a causa provável é sintaxe recente do Java: o Java Designer 5.4 só lista compatibilidade até o Java 8. Evite `var`, `record` e `switch` com `->`.
