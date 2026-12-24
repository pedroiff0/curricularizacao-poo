# Trabalho de Curricularização da Extensão de Programação Orientada à Objetos <!-- omit in toc -->

[![Estrelas](https://img.shields.io/github/stars/pedroiff0/curricularizacao-poo?style=flat&logo=github)](https://github.com/pedroiff0/curricularizacao-poo/stargazers)
[![Status](https://img.shields.io/badge/status-em_desenvolvimento-informational)](#status)

Modelo de classes em Java do domínio da CAVIL, cooperativa de leite. Atividade de Curricularização da Extensão, Programação Orientada a Objetos I.

## Sumário <!-- omit in toc -->

- [Resumo](#resumo)
- [Contexto](#contexto)
  - [Objetivos](#objetivos)
- [Modelos](#modelos)
  - [DER (MySQL Workbench)](#der-mysql-workbench)
  - [Classes](#classes)
  - [Diagrama de classes (Modelio)](#diagrama-de-classes-modelio)
  - [Casos de uso](#casos-de-uso)
- [Tecnologias](#tecnologias)
- [Começando](#começando)
  - [Pré-requisitos](#pré-requisitos)
  - [Instalação](#instalação)
  - [Como executar](#como-executar)
- [Estrutura do projeto](#estrutura-do-projeto)
- [Trabalhando no projeto](#trabalhando-no-projeto)
- [Status](#status)
- [Autores](#autores)

Documentação completa na [Wiki](https://github.com/pedroiff0/curricularizacao-poo/wiki).

## Resumo

A partir do Diagrama Entidade-Relacionamento elaborado para a CAVIL, a turma constrói em Java um modelo orientado a objetos do domínio da coleta de leite: produtores, carreteiros, linhas, coletas, análises, advertências e pagamento. A persistência com JDBC e DAO é opcional. A história do negócio está no [Minimundo](https://github.com/pedroiff0/curricularizacao-poo/wiki/Minimundo).

## Contexto

| Campo | Valor |
| :--- | :--- |
| Instituição | IFF |
| Curso e disciplina | Engenharia de Computação · Programação Orientada a Objetos I |
| Período | 6º |
| Entrega | 23/12/2026 |
| Avaliação | individual, pelas contribuições efetivas no histórico de commits |

### Objetivos

1. Passar da modelagem de dados para a orientada a objetos, sem apenas copiar tabelas.
2. Implementar classes com atributos, construtores, métodos e relacionamentos.
3. Aplicar encapsulamento, e herança e polimorfismo quando fizerem sentido.
4. Usar exceções para manter os objetos consistentes.
5. Entregar o diagrama de classes e, opcionalmente, a persistência com JDBC e DAO.

## Modelos

### DER (MySQL Workbench)

![DER da CAVIL](docs/wiki/imagens/der-cavil.png)

[Versão em PDF](docs/modelos/der-cavil.pdf). Nem toda tabela vira classe: veja [Do DER às classes](https://github.com/pedroiff0/curricularizacao-poo/wiki/Modelos).

### Classes

Pessoa, Cooperado, Carreteiro, EmpresaTerceirizada, Linha, PontoDeColeta, Coleta, Analise, JustificativaNaoColeta, Socorro, Advertencia, PeriodoPagamento, Contracheque e ContrachequeColeta. Atributos e relacionamentos em [Classes, atributos e métodos](https://github.com/pedroiff0/curricularizacao-poo/wiki/Modelo-de-dados).

### Diagrama de classes (Modelio)

É a referência da implementação. Versões por área, com atributos e métodos, em [Modelos](https://github.com/pedroiff0/curricularizacao-poo/wiki/Modelos).

![Visão geral das classes](docs/wiki/imagens/classes-visao-geral.png)

### Casos de uso

![Casos de uso de negócio](docs/wiki/imagens/casos-de-uso.png)

Atividades, estados e sequência também estão em [Modelos](https://github.com/pedroiff0/curricularizacao-poo/wiki/Modelos).

## Tecnologias

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat&logo=openjdk&logoColor=white) ![Eclipse](https://img.shields.io/badge/Eclipse-2C2255?style=flat&logo=eclipseide&logoColor=white) ![MySQL Workbench](https://img.shields.io/badge/MySQL_Workbench-4479A1?style=flat&logo=mysql&logoColor=white) ![Modelio](https://img.shields.io/badge/Modelio-555555?style=flat)

## Começando

### Pré-requisitos

JDK, Git, Eclipse IDE for Java Developers e uma conta no GitHub com o convite do repositório aceito.

### Instalação

```bash
git config --global user.name "Seu Nome"
git config --global user.email "email-da-sua-conta-do-github"
git clone https://github.com/pedroiff0/curricularizacao-poo.git
cd curricularizacao-poo
```

No Eclipse: `File > Import > General > Existing Projects into Workspace`, em `Select root directory` escolha a pasta clonada e clique em `Finish`. O projeto já vem configurado, com `src/` e o pacote `cavil`.

No VS Code, basta abrir a pasta.

O push pede um token (`Settings > Developer settings > Personal access tokens`), não a senha da conta.

### Como executar

No Eclipse: botão direito em `src/cavil/App.java > Run As > Java Application`. No terminal:

```bash
javac -d bin src/cavil/*.java
java -cp bin cavil.App
```

Saída esperada: `Hello Veiga`.

As classes do pacote `cavil` estão vazias, só com o nome. Atributos, construtores e métodos são implementados a partir do diagrama de classes e de [Classes, atributos e métodos](https://github.com/pedroiff0/curricularizacao-poo/wiki/Modelo-de-dados).

## Estrutura do projeto

```text
curricularizacao-poo/        projeto Java
├── src/
│   └── cavil/               pacote com as classes do domínio
│       ├── App.java         classe principal
│       ├── Pessoa.java
│       └── ...
├── docs/modelos/            DER em PDF
├── docs/wiki/               páginas publicadas na Wiki
└── .github/                 modelo de issue e publicação da Wiki
```

Toda classe começa com `package cavil;`.

## Trabalhando no projeto

Cada aluno trabalha na própria branch, criada a partir da `main`.

1. Escolha uma [issue](https://github.com/pedroiff0/curricularizacao-poo/issues) sem responsável e atribua a você.
2. Crie a sua branch:

```bash
git switch main
git pull
git switch -c feat/seu-nome
```

3. Faça commits pequenos e envie:

```bash
git add src/cavil/SuaClasse.java
git commit -m "feat: descreva o que fez"
git push -u origin HEAD
```

4. Abra o pull request para a `main` com `Refs #N` e deixe aberto.
5. Pedro ou o professor revisa e faz o merge. A issue continua aberta para o professor verificar.

Na issue você pode comentar, editar e criar subissues. **Não feche a issue nem faça o merge:** todas as issues ficam abertas. A `main` é protegida e precisa sempre compilar.

Encontrou um problema ou algo que falta? Abra uma [issue nova](https://github.com/pedroiff0/curricularizacao-poo/issues/new/choose) pelo modelo Tarefa.

Dúvida sobre o escopo do projeto? Comente na issue e marque o Pedro (`@pedroiff0`), que está à disposição para ajudar.

Nunca usou Git? Leia [Git e GitHub do zero](https://github.com/pedroiff0/curricularizacao-poo/wiki/Git-e-GitHub-do-zero).

## Status

- [x] DER, issues e classes vazias no pacote `cavil`
- [x] Diagrama de classes ([#1](https://github.com/pedroiff0/curricularizacao-poo/issues/1))

Pendências, uma por issue (situação atualizada na [lista de issues](https://github.com/pedroiff0/curricularizacao-poo/issues)):

### Exceções e classes <!-- omit in toc -->

- [x] [#2](https://github.com/pedroiff0/curricularizacao-poo/issues/2) Exceções do domínio
- [x] [#28](https://github.com/pedroiff0/curricularizacao-poo/issues/28) Enumerações do domínio
- [ ] [#3](https://github.com/pedroiff0/curricularizacao-poo/issues/3) Classe Pessoa
- [ ] [#4](https://github.com/pedroiff0/curricularizacao-poo/issues/4) Classe Cooperado
- [ ] [#5](https://github.com/pedroiff0/curricularizacao-poo/issues/5) Classe Carreteiro
- [ ] [#6](https://github.com/pedroiff0/curricularizacao-poo/issues/6) Classe EmpresaTerceirizada
- [ ] [#7](https://github.com/pedroiff0/curricularizacao-poo/issues/7) Classe Linha
- [ ] [#8](https://github.com/pedroiff0/curricularizacao-poo/issues/8) Classe PontoDeColeta
- [ ] [#9](https://github.com/pedroiff0/curricularizacao-poo/issues/9) Classe Coleta
- [ ] [#10](https://github.com/pedroiff0/curricularizacao-poo/issues/10) Classe Analise
- [ ] [#11](https://github.com/pedroiff0/curricularizacao-poo/issues/11) Classe JustificativaNaoColeta
- [ ] [#12](https://github.com/pedroiff0/curricularizacao-poo/issues/12) Classe Socorro
- [ ] [#13](https://github.com/pedroiff0/curricularizacao-poo/issues/13) Classe Advertencia
- [ ] [#14](https://github.com/pedroiff0/curricularizacao-poo/issues/14) Classe PeriodoPagamento
- [ ] [#15](https://github.com/pedroiff0/curricularizacao-poo/issues/15) Classe Contracheque
- [ ] [#16](https://github.com/pedroiff0/curricularizacao-poo/issues/16) Classe ContrachequeColeta

### Comportamentos <!-- omit in toc -->

- [ ] [#22](https://github.com/pedroiff0/curricularizacao-poo/issues/22) Coleta: situação e foto do Alizarol
- [ ] [#23](https://github.com/pedroiff0/curricularizacao-poo/issues/23) Registrar não coleta com justificativa
- [ ] [#24](https://github.com/pedroiff0/curricularizacao-poo/issues/24) Transferir coletas no socorro
- [ ] [#25](https://github.com/pedroiff0/curricularizacao-poo/issues/25) Comparar análise com a coleta
- [ ] [#26](https://github.com/pedroiff0/curricularizacao-poo/issues/26) Calcular o valor do contracheque
- [ ] [#27](https://github.com/pedroiff0/curricularizacao-poo/issues/27) Advertir e desligar cooperado

### Persistência (opcional) <!-- omit in toc -->

- [ ] [#17](https://github.com/pedroiff0/curricularizacao-poo/issues/17) Conexão JDBC
- [ ] [#18](https://github.com/pedroiff0/curricularizacao-poo/issues/18) DAO de pessoas e empresa
- [ ] [#19](https://github.com/pedroiff0/curricularizacao-poo/issues/19) DAO de linha e coleta
- [ ] [#20](https://github.com/pedroiff0/curricularizacao-poo/issues/20) DAO de pagamento

<div align="center">

## Autores

<table>
  <tr>
    <td align="center"><a href="https://github.com/pedroiff0"><img src="https://github.com/pedroiff0.png?size=120" width="80" height="80" alt="Pedro Henrique Rocha de Andrade" /><br /><sub><b>Pedro Henrique Rocha de Andrade</b></sub></a><br />Mantenedor, modelo de classes</td>
    <td align="center"><a href="https://github.com/jojoelwe"><img src="https://github.com/jojoelwe.png?size=120" width="80" height="80" alt="Joel Quinelato" /><br /><sub><b>Joel Quinelato</b></sub></a><br />Colaborador</td>
    <td align="center"><a href="https://github.com/igorsl12"><img src="https://github.com/igorsl12.png?size=120" width="80" height="80" alt="Igor Lima" /><br /><sub><b>Igor Lima</b></sub></a><br />Colaborador</td>
    <td align="center"><a href="https://github.com/Bren0-lz"><img src="https://github.com/Bren0-lz.png?size=120" width="80" height="80" alt="Breno Luiz" /><br /><sub><b>Breno Luiz</b></sub></a><br />Colaborador</td>
  </tr>
  <tr>
    <td align="center"><a href="https://github.com/pietranreis"><img src="https://github.com/pietranreis.png?size=120" width="80" height="80" alt="pietranreis" /><br /><sub><b>pietranreis</b></sub></a><br />Colaborador</td>
    <td align="center"><a href="https://github.com/amandamoraes19"><img src="https://github.com/amandamoraes19.png?size=120" width="80" height="80" alt="amandamoraes19" /><br /><sub><b>amandamoraes19</b></sub></a><br />Colaborador</td>
    <td align="center"><a href="https://github.com/GianXim"><img src="https://github.com/GianXim.png?size=120" width="80" height="80" alt="GianXim" /><br /><sub><b>GianXim</b></sub></a><br />Colaborador</td>
    <td align="center"><a href="https://github.com/brunopassos13"><img src="https://github.com/brunopassos13.png?size=120" width="80" height="80" alt="brunopassos13" /><br /><sub><b>brunopassos13</b></sub></a><br />Colaborador</td>
  </tr>
  <tr>
    <td align="center"><a href="https://github.com/StrawberryMorning"><img src="https://github.com/StrawberryMorning.png?size=120" width="80" height="80" alt="StrawberryMorning" /><br /><sub><b>StrawberryMorning</b></sub></a><br />Colaborador</td>
    <td align="center"><a href="https://github.com/Bernardo-Rainha"><img src="https://github.com/Bernardo-Rainha.png?size=120" width="80" height="80" alt="Bernardo Rainha" /><br /><sub><b>Bernardo Rainha</b></sub></a><br />Colaborador</td>
    <td align="center"><a href="https://github.com/alanysdutra16-commits"><img src="https://github.com/alanysdutra16-commits.png?size=120" width="80" height="80" alt="alanysdutra16-commits" /><br /><sub><b>alanysdutra16-commits</b></sub></a><br />Colaborador</td>
    <td align="center"><a href="https://github.com/abronjames"><img src="https://github.com/abronjames.png?size=120" width="80" height="80" alt="abronjames" /><br /><sub><b>abronjames</b></sub></a><br />Colaborador</td>
  </tr>
  <tr>
    <td align="center"><a href="https://github.com/BernardoPimentel-25"><img src="https://github.com/BernardoPimentel-25.png?size=120" width="80" height="80" alt="BernardoPimentel-25" /><br /><sub><b>BernardoPimentel-25</b></sub></a><br />Colaborador</td>
    <td align="center"><a href="https://github.com/IsaacSalles2005"><img src="https://github.com/IsaacSalles2005.png?size=120" width="80" height="80" alt="Isaac Salles" /><br /><sub><b>Isaac Salles</b></sub></a><br />Colaborador</td>
    <td align="center"><a href="https://github.com/potentus-pixel"><img src="https://github.com/potentus-pixel.png?size=120" width="80" height="80" alt="Arthur Potente" /><br /><sub><b>Arthur Potente</b></sub></a><br />Colaborador</td>
    <td align="center"><a href="https://github.com/Fernandes-Bento"><img src="https://github.com/Fernandes-Bento.png?size=120" width="80" height="80" alt="Fernandes-Bento" /><br /><sub><b>Fernandes-Bento</b></sub></a><br />Colaborador</td>
  </tr>
</table>


<!--
[![Contribuidores](https://contrib.rocks/image?repo=pedroiff0/curricularizacao-poo)](https://github.com/pedroiff0/curricularizacao-poo/graphs/contributors)
--> 

</div>

---

<div align="center">

<img src="https://api.iconify.design/mdi/star-shooting.svg?color=%23c678dd" width="20" valign="middle" /> *"Keep looking up."*

<!-- 
<img src="https://raw.githubusercontent.com/pedroiff0/pedroiff0/main/assets/pedroiff0.gif" width="480" alt="pedroiff0" />
--> 

</div>
