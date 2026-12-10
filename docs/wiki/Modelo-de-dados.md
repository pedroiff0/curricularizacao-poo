# Domínio e modelo de dados

Para quem não participou do levantamento na Cavil: esta página e a documentação do projeto bastam para começar. A referência das classes é o DER (14 tabelas).

## O negócio em poucas linhas

A Cavil é uma cooperativa de leite. Os produtores (cooperados) têm pontos de coleta organizados em linhas. Carreteiros, de empresas terceirizadas, coletam o leite, medem o volume na régua e fazem o teste de Alizarol. Na sede, o laboratório analisa e confere. No fechamento, cada cooperado recebe um contracheque pelo leite entregue.

## Entidades

Chaves `id` e chaves estrangeiras não viram atributos: o relacionamento é uma referência ao objeto.

| Classe | Atributos | Relacionamentos |
| --- | --- | --- |
| `Pessoa` | `String` nome, telefone, cpf (opcional) | generaliza `Cooperado` e `Carreteiro` |
| `Cooperado` | `String` matricula; `LocalDate` dataCadastro | pontos de coleta, advertências, contracheques |
| `Carreteiro` | `boolean` ativo; `LocalDate` dataCadastro | empresa terceirizada, coletas, socorros |
| `EmpresaTerceirizada` | `String` nome, cnpj | carreteiros |
| `Linha` | `String` nome, cor | pontos de coleta |
| `PontoDeColeta` | `String` endereco; `int` ordem | um cooperado e uma linha |
| `Coleta` | `LocalDateTime` dataHora; `BigDecimal` litros; `Boolean` alizarolConforme; `String` observacao, fotoUrl; `SituacaoColeta` situacao | um ponto de coleta; carreteiro e socorro opcionais |
| `Analise` | `LocalDateTime` dataHora; `boolean` alizarolLaboratorio; `BigDecimal` litrosConferidos; `String` observacao | uma coleta |
| `JustificativaNaoColeta` | `MotivoNaoColeta` motivo; `String` descricao; `LocalDateTime` dataHora | uma coleta |
| `Socorro` | `LocalDateTime` dataHora; `String` motivo | um carreteiro |
| `Advertencia` | `LocalDate` data; `MotivoAdvertencia` motivo; `String` observacao (opcional) | um cooperado |
| `PeriodoPagamento` | `LocalDate` inicio, fim; `BigDecimal` valorLitro | contracheques |
| `Contracheque` | total de litros e valor são calculados | um cooperado e um período |
| `ContrachequeColeta` | | liga um contracheque a uma coleta |

Em `Coleta`, litros, alizarol, foto e observação podem ficar vazios.

## Valores fixos (`enum`)

- `SituacaoColeta`: `INFORMADA`, `COLETADA`, `NAO_COLETADA`, `LANCADA`, `ANALISADA`, `PAGA`.
- `MotivoNaoColeta`: `PORTEIRA_FECHADA`, `LEITE_NAO_PRONTO`, `ACESSO_IMPOSSIVEL`, `OUTRO`.
- `MotivoAdvertencia`: `LEITE_ESTRAGADO`, `MANIPULACAO_VOLUME`.

## Regras de negócio

Só entram as confirmadas, com o mesmo código da documentação.

| Código | Regra |
| --- | --- |
| RN01 | A coleta é feita a cada 48 horas |
| RN02 | O volume registrado é o lido na régua do produtor |
| RN03 | O carreteiro faz o teste de Alizarol em toda coleta |
| RN04 | Se o Alizarol acusar leite estragado, o carreteiro tira foto do resultado |
| RN05 | Se não houver coleta, o carreteiro informa o motivo |
| RN07 | O leite perdido é descontado do contracheque da empresa do carreteiro |
| RN08 | No socorro, outro carreteiro assume um ou mais pontos; a coleta é transferida integralmente |
| RN09 | O laboratório compara a análise com o Alizarol do carreteiro e confere a quantidade |
| RN10 | O fechamento só ocorre com o relatório concluído e o contracheque feito e entregue |
| RN11 | O contracheque usa a litragem precificada e o valor da corretora |
| RN12 | Se os dados não batem, o carreteiro separa o leite em recipientes para identificar o produtor |
| RN13 | O produtor é advertido por leite estragado ou tentativa de manipular o volume; na 3ª advertência é desligado |
| RN14 | O aplicativo funciona sem conexão e envia os dados quando houver rede |
| RN15 | O carreteiro não altera um lançamento errado; avisa a Cavil, que corrige |
| RN17 | O funcionamento é das 07h às 17h |
| RN19 | Em contingência, o registro é feito na Folha de Coleta |

Nem toda regra vira código: o que importa para a atividade é o modelo de classes.
