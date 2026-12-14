# Domínio e modelo de dados

Para quem não participou do levantamento na Cavil: esta página e a documentação do projeto bastam para começar. A referência são as entidades listadas no enunciado, com atributos do DER.

## O negócio em poucas linhas

A Cavil é uma cooperativa de leite. Os produtores (cooperados) têm pontos de coleta organizados em linhas. Carreteiros, de empresas terceirizadas, coletam o leite, medem o volume na régua e fazem o teste de Alizarol. Na sede, o laboratório analisa e confere. No fechamento, cada cooperado recebe um contracheque pelo leite entregue.

## Entidades

Só viram classe as entidades do enunciado. O DER atual tem outras tabelas (veículo, rota, viagem, tanque, visita), que ficam fora. Chaves `id`, chaves estrangeiras e campos de sincronização (`uuid_app`, `recebido_em`, `origem_registro`) não viram atributos.

| Classe | Atributos | Relacionamentos |
| --- | --- | --- |
| `Pessoa` | `String` nome, telefone, cpf (opcional) | generaliza `Cooperado` e `Carreteiro` |
| `Cooperado` | `String` matricula; `LocalDateTime` cadastradoEm | pontos de coleta, advertências, contracheques |
| `Carreteiro` | `String` codigo, cnh (opcional); `boolean` ativo; `LocalDateTime` cadastradoEm | empresa terceirizada, coletas, socorros |
| `EmpresaTerceirizada` | `String` razaoSocial, cnpj; `boolean` ativo | carreteiros |
| `Linha` | `String` codigo, nome, cor; `boolean` ativo | pontos de coleta |
| `PontoDeColeta` | `String` codigo, nome, endereco, municipio, uf; `int` ordem; `BigDecimal` latitude, longitude (opcionais); `boolean` ativo | um cooperado proprietário e uma linha |
| `Coleta` | `LocalDateTime` dataHoraCampo, finalizadoEm; `BigDecimal` litros, leituraRegua, temperaturaCelsius; `Boolean` alizarolConforme; `String` fotoAlizarolUrl, fotoReguaUrl, codigoAmostra, codigoLacre, observacao, responsavelNoLocal; `SituacaoColeta` situacao | um ponto de coleta; carreteiro e socorro opcionais |
| `Analise` | `LocalDateTime` dataHora; `boolean` alizarolLaboratorio; `BigDecimal` litrosConferidos; `String` observacao | uma coleta |
| `JustificativaNaoColeta` | `MotivoNaoColeta` motivo; `String` descricao; `LocalDateTime` dataHora | uma coleta |
| `Socorro` | `LocalDateTime` solicitadoEm; `String` motivo | um carreteiro |
| `Advertencia` | `int` numero; `MotivoAdvertencia` motivo; `String` descricao, responsavel; `LocalDateTime` emitidaEm | um cooperado; coleta opcional |
| `PeriodoPagamento` | `LocalDate` inicio, fim; `BigDecimal` valorLitro | contracheques |
| `Contracheque` | total de litros e valor são calculados | um cooperado e um período |
| `ContrachequeColeta` | | liga um contracheque a uma coleta |

Em `Coleta`, os dados medidos, fotos e observação podem ficar vazios.

## Valores fixos (`enum`)

- `SituacaoColeta`: `INFORMADA`, `COLETADA`, `NAO_COLETADA`, `LANCADA`, `ANALISADA`, `PAGA`.
- `MotivoNaoColeta`: `PORTEIRA_FECHADA`, `LEITE_NAO_PRONTO`, `ACESSO_IMPOSSIVEL`, `OUTRO`.
- `MotivoAdvertencia`: `LEITE_ESTRAGADO`, `MANIPULACAO_VOLUME`.
