# Classes, atributos e métodos

Guia para implementar qualquer issue. O negócio está no [Minimundo](Minimundo) e os desenhos em [Modelos](Modelos). Tudo fica no pacote `cavil`, um arquivo por classe ou `enum`.

## Sumário

[Regras gerais](#regras-gerais) · [Ordem sugerida](#ordem-sugerida) · [Exceções](#exceções) · [Enumerações](#enumerações) · [Classes](#classe-pessoa) · [Exemplo de uso](#exemplo-de-uso) · [Persistência](#persistência-opcional)

## Regras gerais

- Atributos `private`. Todo atributo tem `get` (ou `is`, para `boolean`). `set` só quando não houver método para a mudança.
- Relacionamento guarda o objeto ou a lista, nunca o `id`. Cada classe abaixo diz o que guarda; o que não está listado não precisa ser guardado.
- Listas começam vazias e o `get` devolve uma cópia: `return new ArrayList<>(pontos);`.
- Situação inválida lança exceção **antes** de alterar qualquer coisa.
- Valores em litros e dinheiro usam `BigDecimal`; datas usam `java.time`.
- As assinaturas e regras daqui são o combinado entre as classes. Precisa mudar? Comente na issue.

## Ordem sugerida

É só sugestão: cada um pega a issue que quiser.

1. Exceções ([#2](https://github.com/pedroiff0/curricularizacao-poo/issues/2)) e enumerações ([#28](https://github.com/pedroiff0/curricularizacao-poo/issues/28)).
2. `Pessoa`, `EmpresaTerceirizada`, `Linha`, `PeriodoPagamento`, `JustificativaNaoColeta`.
3. `Cooperado`, `Carreteiro`, depois `PontoDeColeta` e `Coleta`.
4. `Analise`, `Socorro`, `Advertencia`, `Contracheque`, `ContrachequeColeta`.
5. Comportamentos ([#22](https://github.com/pedroiff0/curricularizacao-poo/issues/22) a [#27](https://github.com/pedroiff0/curricularizacao-poo/issues/27)) e, se quiser, persistência.

**Se faltar algo de um colega:** comente na issue dele e abra o seu PR depois. Se não quiser esperar, crie só a assinatura que está aqui, com `throw new UnsupportedOperationException();` no corpo, e avise no PR.

**Classe e comportamento:** a issue da classe entrega atributos, construtor, `get` e os métodos simples. Métodos marcados com outra issue são daquela issue.

## Exceções

Issue [#2](https://github.com/pedroiff0/curricularizacao-poo/issues/2).

| Classe | Herda de | Quando usar |
| --- | --- | --- |
| `CavilException` | `Exception` | base das exceções do domínio |
| `DadoInvalidoException` | `CavilException` | um valor informado não é aceito |
| `OperacaoNaoPermitidaException` | `CavilException` | a situação do objeto não permite a operação |

Cada uma tem um construtor `(String mensagem)` que chama `super(mensagem)`. Como são verificadas, quem lança declara `throws CavilException` (ou a filha).

```java
if (nome == null || nome.isBlank()) {
    throw new DadoInvalidoException("nome obrigatório");
}
```

## Enumerações

Issue [#28](https://github.com/pedroiff0/curricularizacao-poo/issues/28).

| `enum` | Valores |
| --- | --- |
| `SituacaoColeta` | `INFORMADA`, `COLETADA`, `NAO_COLETADA`, `LANCADA`, `ANALISADA`, `PAGA` |
| `MotivoNaoColeta` | `PORTEIRA_FECHADA`, `LEITE_NAO_PRONTO`, `ACESSO_IMPOSSIVEL`, `OUTRO` |
| `MotivoAdvertencia` | `LEITE_ESTRAGADO`, `MANIPULACAO_VOLUME` |

Sequência da coleta: `INFORMADA` → `COLETADA` → `LANCADA` → `ANALISADA` → `PAGA`. De `INFORMADA` também se vai para `NAO_COLETADA`, que é final. O socorro não muda a situação.

## Classe Pessoa

Issue [#3](https://github.com/pedroiff0/curricularizacao-poo/issues/3). Classe abstrata com o que é comum a quem tem cadastro na cooperativa.

*Ordem sugerida: depois de [#2](https://github.com/pedroiff0/curricularizacao-poo/issues/2).*

**Atributos**

- `nome`: `String`
- `telefone`: `String`
- `cpf`: `String` (pode ficar vazio)

**Construtor** `Pessoa(String nome, String telefone, String cpf)`

Recebe os três dados. O `cpf` pode ser `null`.

**Métodos**

| Método | Retorno | O que faz | Issue |
| --- | --- | --- | --- |
| `alterarContato(String nome, String telefone)` | `void` | Troca o nome e o telefone. | [#3](https://github.com/pedroiff0/curricularizacao-poo/issues/3) |

**Regras de validação**

| Operação | Condição inválida | Exceção |
| --- | --- | --- |
| construtor, `alterarContato` | nome ou telefone nulo ou em branco | `DadoInvalidoException` |
| construtor | `cpf` informado sem 11 dígitos | `DadoInvalidoException` |

## Classe Cooperado

Issue [#4](https://github.com/pedroiff0/curricularizacao-poo/issues/4). Produtor que entrega o leite. Herda de `Pessoa`.

*Ordem sugerida: depois de [#3](https://github.com/pedroiff0/curricularizacao-poo/issues/3), [#2](https://github.com/pedroiff0/curricularizacao-poo/issues/2), [#28](https://github.com/pedroiff0/curricularizacao-poo/issues/28).*

**Atributos**

- `matricula`: `String`
- `cadastradoEm`: `LocalDateTime`
- `desligadoEm`: `LocalDate` (pode ficar vazio)

**Relacionamentos que a classe guarda**

- `List<PontoDeColeta>` pontos: os tanques dele.
- `List<Advertencia>` advertencias: as advertências recebidas.
- `List<Contracheque>` contracheques: os pagamentos.

**Construtor** `Cooperado(String nome, String telefone, String cpf, String matricula)`

Chama `super(...)`, preenche `cadastradoEm` com o momento atual e começa com as listas vazias.

**Métodos**

| Método | Retorno | O que faz | Issue |
| --- | --- | --- | --- |
| `advertir(MotivoAdvertencia motivo, String descricao, String responsavel, Coleta coleta)` | `Advertencia` | Cria uma `Advertencia` com `numero` igual à quantidade atual mais 1, guarda e devolve. Na terceira, chama `desligar` com a data de hoje. A `coleta` pode ser `null`. | [#27](https://github.com/pedroiff0/curricularizacao-poo/issues/27) |
| `desligar(LocalDate data)` | `void` | Preenche `desligadoEm` com a data informada. | [#27](https://github.com/pedroiff0/curricularizacao-poo/issues/27) |
| `isAtivo()` | `boolean` | Verdadeiro enquanto `desligadoEm` for `null`. | [#4](https://github.com/pedroiff0/curricularizacao-poo/issues/4) |
| `adicionarPonto(PontoDeColeta ponto)` | `void` | Inclui o ponto na lista, sem repetir. | [#4](https://github.com/pedroiff0/curricularizacao-poo/issues/4) |
| `adicionarContracheque(Contracheque c)` | `void` | Inclui o contracheque na lista. | [#4](https://github.com/pedroiff0/curricularizacao-poo/issues/4) |

**Regras de validação**

| Operação | Condição inválida | Exceção |
| --- | --- | --- |
| construtor | `matricula` nula ou em branco | `DadoInvalidoException` |
| `advertir` | motivo nulo, descrição ou responsável em branco | `DadoInvalidoException` |
| `advertir`, `desligar` | cooperado já desligado | `OperacaoNaoPermitidaException` |
| `desligar` | data nula | `DadoInvalidoException` |

## Classe Carreteiro

Issue [#5](https://github.com/pedroiff0/curricularizacao-poo/issues/5). Motorista de empresa terceirizada que coleta o leite. Herda de `Pessoa`.

*Ordem sugerida: depois de [#3](https://github.com/pedroiff0/curricularizacao-poo/issues/3), [#6](https://github.com/pedroiff0/curricularizacao-poo/issues/6).*

**Atributos**

- `codigo`: `String`
- `cnh`: `String` (pode ficar vazio)
- `ativo`: `boolean`
- `cadastradoEm`: `LocalDateTime`

**Relacionamentos que a classe guarda**

- `EmpresaTerceirizada` empresa: quem o emprega.
- `List<Coleta>` coletas: as coletas sob sua responsabilidade.
- `List<Socorro>` socorros: os socorros em que aparece, como solicitante ou substituto.

**Construtor** `Carreteiro(String nome, String telefone, String cpf, String codigo, EmpresaTerceirizada empresa)`

Começa ativo, com `cadastradoEm` no momento atual, `cnh` vazia e listas vazias. Registra-se na empresa com `empresa.adicionarCarreteiro(this)`.

**Métodos**

| Método | Retorno | O que faz | Issue |
| --- | --- | --- | --- |
| `ativar()` | `void` | Marca `ativo` como verdadeiro. | [#5](https://github.com/pedroiff0/curricularizacao-poo/issues/5) |
| `desativar()` | `void` | Marca `ativo` como falso. | [#5](https://github.com/pedroiff0/curricularizacao-poo/issues/5) |
| `adicionarColeta(Coleta coleta)` | `void` | Inclui a coleta na lista, sem repetir. | [#5](https://github.com/pedroiff0/curricularizacao-poo/issues/5) |
| `removerColeta(Coleta coleta)` | `void` | Retira a coleta da lista. | [#5](https://github.com/pedroiff0/curricularizacao-poo/issues/5) |
| `adicionarSocorro(Socorro socorro)` | `void` | Inclui o socorro na lista. | [#5](https://github.com/pedroiff0/curricularizacao-poo/issues/5) |

**Regras de validação**

| Operação | Condição inválida | Exceção |
| --- | --- | --- |
| construtor | `codigo` em branco ou empresa nula | `DadoInvalidoException` |
| `adicionarColeta` | carreteiro inativo | `OperacaoNaoPermitidaException` |

## Classe EmpresaTerceirizada

Issue [#6](https://github.com/pedroiff0/curricularizacao-poo/issues/6). Empresa que emprega os carreteiros e fornece os veículos.

*Ordem sugerida: depois de [#2](https://github.com/pedroiff0/curricularizacao-poo/issues/2).*

**Atributos**

- `razaoSocial`: `String`
- `cnpj`: `String`
- `ativo`: `boolean`

**Relacionamentos que a classe guarda**

- `List<Carreteiro>` carreteiros: os motoristas dela.

**Construtor** `EmpresaTerceirizada(String razaoSocial, String cnpj)`

Começa ativa e sem carreteiros.

**Métodos**

| Método | Retorno | O que faz | Issue |
| --- | --- | --- | --- |
| `adicionarCarreteiro(Carreteiro c)` | `void` | Inclui o carreteiro, sem repetir. | [#6](https://github.com/pedroiff0/curricularizacao-poo/issues/6) |
| `ativar()` | `void` | Marca `ativo` como verdadeiro. | [#6](https://github.com/pedroiff0/curricularizacao-poo/issues/6) |
| `desativar()` | `void` | Marca `ativo` como falso. | [#6](https://github.com/pedroiff0/curricularizacao-poo/issues/6) |

**Regras de validação**

| Operação | Condição inválida | Exceção |
| --- | --- | --- |
| construtor | razão social em branco ou `cnpj` sem 14 dígitos | `DadoInvalidoException` |

## Classe Linha

Issue [#7](https://github.com/pedroiff0/curricularizacao-poo/issues/7). Trajeto que agrupa pontos de coleta.

*Ordem sugerida: depois de [#2](https://github.com/pedroiff0/curricularizacao-poo/issues/2).*

**Atributos**

- `codigo`: `String`
- `nome`: `String`
- `cor`: `String`
- `ativo`: `boolean`

**Relacionamentos que a classe guarda**

- `List<PontoDeColeta>` pontos: os pontos da linha.

**Construtor** `Linha(String codigo, String nome, String cor)`

Começa ativa e sem pontos.

**Métodos**

| Método | Retorno | O que faz | Issue |
| --- | --- | --- | --- |
| `adicionarPonto(PontoDeColeta ponto)` | `void` | Inclui o ponto, sem repetir. | [#7](https://github.com/pedroiff0/curricularizacao-poo/issues/7) |
| `removerPonto(PontoDeColeta ponto)` | `void` | Retira o ponto. | [#7](https://github.com/pedroiff0/curricularizacao-poo/issues/7) |
| `pontosEmOrdem()` | `List<PontoDeColeta>` | Devolve uma cópia da lista, ordenada por `ordem`. | [#7](https://github.com/pedroiff0/curricularizacao-poo/issues/7) |

**Regras de validação**

| Operação | Condição inválida | Exceção |
| --- | --- | --- |
| construtor | `codigo`, `nome` ou `cor` em branco | `DadoInvalidoException` |
| `adicionarPonto` | ponto nulo | `DadoInvalidoException` |

## Classe PontoDeColeta

Issue [#8](https://github.com/pedroiff0/curricularizacao-poo/issues/8). Local do tanque onde o leite é recolhido.

*Ordem sugerida: depois de [#4](https://github.com/pedroiff0/curricularizacao-poo/issues/4), [#7](https://github.com/pedroiff0/curricularizacao-poo/issues/7).*

**Atributos**

- `codigo`: `String`
- `nome`: `String`
- `endereco`: `String`
- `municipio`: `String`
- `uf`: `String`
- `ordem`: `int`
- `latitude`: `BigDecimal` (pode ficar vazio)
- `longitude`: `BigDecimal` (pode ficar vazio)
- `ativo`: `boolean`

**Relacionamentos que a classe guarda**

- `Cooperado` cooperado: o proprietário.
- `Linha` linha: a linha a que pertence.

**Construtor** `PontoDeColeta(String codigo, String nome, String endereco, String municipio, String uf, int ordem, Cooperado cooperado, Linha linha)`

Começa ativo, sem latitude e longitude. Registra-se com `cooperado.adicionarPonto(this)` e `linha.adicionarPonto(this)`.

**Métodos**

| Método | Retorno | O que faz | Issue |
| --- | --- | --- | --- |
| `reordenar(int novaOrdem)` | `void` | Troca a `ordem` de visita. | [#8](https://github.com/pedroiff0/curricularizacao-poo/issues/8) |
| `desativar()` | `void` | Marca `ativo` como falso. | [#8](https://github.com/pedroiff0/curricularizacao-poo/issues/8) |

**Regras de validação**

| Operação | Condição inválida | Exceção |
| --- | --- | --- |
| construtor | `codigo` ou `nome` em branco, `uf` sem 2 letras, cooperado ou linha nulos | `DadoInvalidoException` |
| construtor, `reordenar` | `ordem` menor que 1 | `DadoInvalidoException` |

## Classe Coleta

Issue [#9](https://github.com/pedroiff0/curricularizacao-poo/issues/9). Recolhimento do leite de um ponto. Muda de situação ao longo do ciclo de vida.

*Ordem sugerida: depois de [#8](https://github.com/pedroiff0/curricularizacao-poo/issues/8), [#28](https://github.com/pedroiff0/curricularizacao-poo/issues/28), [#2](https://github.com/pedroiff0/curricularizacao-poo/issues/2).*

**Atributos**

- `dataHoraCampo`: `LocalDateTime` (pode ficar vazio)
- `finalizadoEm`: `LocalDateTime` (pode ficar vazio)
- `litros`: `BigDecimal` (pode ficar vazio)
- `leituraRegua`: `BigDecimal` (pode ficar vazio)
- `temperaturaCelsius`: `BigDecimal` (pode ficar vazio)
- `alizarolConforme`: `Boolean` (pode ficar vazio)
- `fotoAlizarolUrl`: `String` (pode ficar vazio)
- `fotoReguaUrl`: `String` (pode ficar vazio)
- `codigoAmostra`: `String` (pode ficar vazio)
- `codigoLacre`: `String` (pode ficar vazio)
- `observacao`: `String` (pode ficar vazio)
- `responsavelNoLocal`: `String` (pode ficar vazio)
- `situacao`: `SituacaoColeta`

**Relacionamentos que a classe guarda**

- `PontoDeColeta` ponto: de onde o leite sai.
- `Carreteiro` carreteiro: quem coleta (vazio até haver responsável).
- `Socorro` socorro: vazio se não houve socorro.
- `Analise` analise: vazia até a análise.
- `JustificativaNaoColeta` justificativa: vazia se houve coleta.

**Construtor** `Coleta(PontoDeColeta ponto)`

Recebe o ponto e começa `INFORMADA`, com os demais dados vazios. Os campos sem método no diagrama (temperatura, foto da régua, amostra, lacre, observação, responsável no local) usam `set`.

**Métodos**

| Método | Retorno | O que faz | Issue |
| --- | --- | --- | --- |
| `registrar(Carreteiro carreteiro, BigDecimal litros, BigDecimal leituraRegua, boolean alizarolConforme, String fotoAlizarolUrl)` | `void` | Guarda carreteiro, litros, leitura da régua, resultado do Alizarol e foto; preenche `dataHoraCampo` e `finalizadoEm`; chama `carreteiro.adicionarColeta(this)`; muda para `COLETADA`. | [#22](https://github.com/pedroiff0/curricularizacao-poo/issues/22) |
| `naoColetar(JustificativaNaoColeta justificativa)` | `void` | Guarda a justificativa e muda para `NAO_COLETADA`. | [#23](https://github.com/pedroiff0/curricularizacao-poo/issues/23) |
| `transferirPara(Carreteiro substituto, Socorro socorro)` | `void` | Retira a coleta da lista do solicitante do socorro, entrega ao substituto (`substituto.adicionarColeta(this)`), passa a tê-lo como carreteiro e guarda o socorro. A situação continua `INFORMADA`. | [#24](https://github.com/pedroiff0/curricularizacao-poo/issues/24) |
| `lancar()` | `void` | De `COLETADA` para `LANCADA`. | [#22](https://github.com/pedroiff0/curricularizacao-poo/issues/22) |
| `analisar(Analise analise)` | `void` | Guarda a análise; de `LANCADA` para `ANALISADA`. | [#22](https://github.com/pedroiff0/curricularizacao-poo/issues/22) |
| `pagar()` | `void` | De `ANALISADA` para `PAGA`. | [#22](https://github.com/pedroiff0/curricularizacao-poo/issues/22) |

**Regras de validação**

| Operação | Condição inválida | Exceção |
| --- | --- | --- |
| `registrar`, `naoColetar`, `transferirPara` | situação diferente de `INFORMADA` | `OperacaoNaoPermitidaException` |
| `registrar` | carreteiro nulo, litros ou leitura negativos ou nulos | `DadoInvalidoException` |
| `registrar` | Alizarol não conforme sem foto | `DadoInvalidoException` |
| `naoColetar` | justificativa nula | `DadoInvalidoException` |
| `transferirPara` | substituto nulo ou igual ao solicitante do socorro | `DadoInvalidoException` |
| `lancar`, `analisar`, `pagar` | fora da sequência de situações | `OperacaoNaoPermitidaException` |

## Classe Analise

Issue [#10](https://github.com/pedroiff0/curricularizacao-poo/issues/10). Resultado do laboratório para uma coleta.

*Ordem sugerida: depois de [#9](https://github.com/pedroiff0/curricularizacao-poo/issues/9).*

**Atributos**

- `dataHora`: `LocalDateTime`
- `alizarolLaboratorio`: `boolean`
- `litrosConferidos`: `BigDecimal`
- `observacao`: `String` (pode ficar vazio)

**Relacionamentos que a classe guarda**

- `Coleta` coleta: a coleta analisada.

**Construtor** `Analise(Coleta coleta, boolean alizarolLaboratorio, BigDecimal litrosConferidos, String observacao)`

Preenche `dataHora` com o momento atual. Quem liga a análise à coleta é `coleta.analisar(analise)`.

**Métodos**

| Método | Retorno | O que faz | Issue |
| --- | --- | --- | --- |
| `divergeAlizarol()` | `boolean` | Verdadeiro se `alizarolLaboratorio` for diferente de `alizarolConforme` da coleta. | [#25](https://github.com/pedroiff0/curricularizacao-poo/issues/25) |
| `divergeLitros()` | `boolean` | Verdadeiro se `litrosConferidos` for diferente de `litros` da coleta. Compare com `compareTo`, não com `equals`. | [#25](https://github.com/pedroiff0/curricularizacao-poo/issues/25) |

**Regras de validação**

| Operação | Condição inválida | Exceção |
| --- | --- | --- |
| construtor | coleta nula, litros nulos ou negativos | `DadoInvalidoException` |
| `divergeAlizarol`, `divergeLitros` | coleta sem dados de campo | `OperacaoNaoPermitidaException` |

## Classe JustificativaNaoColeta

Issue [#11](https://github.com/pedroiff0/curricularizacao-poo/issues/11). Motivo de uma coleta não ter acontecido.

*Ordem sugerida: depois de [#28](https://github.com/pedroiff0/curricularizacao-poo/issues/28).*

**Atributos**

- `motivo`: `MotivoNaoColeta`
- `descricao`: `String`
- `dataHora`: `LocalDateTime`

**Construtor** `JustificativaNaoColeta(MotivoNaoColeta motivo, String descricao)`

Preenche `dataHora` com o momento atual.

**Regras de validação**

| Operação | Condição inválida | Exceção |
| --- | --- | --- |
| construtor | motivo nulo | `DadoInvalidoException` |
| construtor | motivo `OUTRO` sem descrição | `DadoInvalidoException` |

## Classe Socorro

Issue [#12](https://github.com/pedroiff0/curricularizacao-poo/issues/12). Pedido de ajuda de um carreteiro que não pode continuar.

*Ordem sugerida: depois de [#5](https://github.com/pedroiff0/curricularizacao-poo/issues/5), [#9](https://github.com/pedroiff0/curricularizacao-poo/issues/9).*

**Atributos**

- `solicitadoEm`: `LocalDateTime`
- `motivo`: `String`

**Relacionamentos que a classe guarda**

- `Carreteiro` solicitante: quem pediu ajuda.
- `Carreteiro` substituto: quem assume.
- `List<Coleta>` coletas: as coletas transferidas.

**Construtor** `Socorro(Carreteiro solicitante, Carreteiro substituto, String motivo)`

Antes do socorro, a coleta é distribuída ao carreteiro com `carreteiro.adicionarColeta(coleta)`. O construtor preenche `solicitadoEm` e chama `adicionarSocorro(this)` nos dois carreteiros.

**Métodos**

| Método | Retorno | O que faz | Issue |
| --- | --- | --- | --- |
| `adicionarColeta(Coleta coleta)` | `void` | Inclui a coleta na lista, sem repetir. | [#12](https://github.com/pedroiff0/curricularizacao-poo/issues/12) |
| `transferirColetas()` | `void` | Chama `transferirPara(substituto, this)` em cada coleta da lista. | [#24](https://github.com/pedroiff0/curricularizacao-poo/issues/24) |

**Regras de validação**

| Operação | Condição inválida | Exceção |
| --- | --- | --- |
| construtor | carreteiros nulos ou iguais, motivo em branco | `DadoInvalidoException` |
| construtor | substituto inativo | `OperacaoNaoPermitidaException` |
| `adicionarColeta` | coleta que não está na lista do solicitante ou não está `INFORMADA` | `OperacaoNaoPermitidaException` |
| `transferirColetas` | nenhuma coleta na lista | `OperacaoNaoPermitidaException` |

## Classe Advertencia

Issue [#13](https://github.com/pedroiff0/curricularizacao-poo/issues/13). Registro de falta de um cooperado.

*Ordem sugerida: depois de [#4](https://github.com/pedroiff0/curricularizacao-poo/issues/4), [#28](https://github.com/pedroiff0/curricularizacao-poo/issues/28).*

**Atributos**

- `numero`: `int`
- `motivo`: `MotivoAdvertencia`
- `descricao`: `String`
- `responsavel`: `String`
- `emitidaEm`: `LocalDateTime`

**Relacionamentos que a classe guarda**

- `Cooperado` cooperado: quem foi advertido.
- `Coleta` coleta: a coleta que motivou (pode ficar vazia).

**Construtor** `Advertencia(Cooperado cooperado, int numero, MotivoAdvertencia motivo, String descricao, String responsavel, Coleta coleta)`

Preenche `emitidaEm` com o momento atual. Quem cria a advertência é `cooperado.advertir(...)`.

**Regras de validação**

| Operação | Condição inválida | Exceção |
| --- | --- | --- |
| construtor | cooperado ou motivo nulo, `numero` fora de 1 a 3, descrição ou responsável em branco | `DadoInvalidoException` |

## Classe PeriodoPagamento

Issue [#14](https://github.com/pedroiff0/curricularizacao-poo/issues/14). Intervalo pago e o preço do litro nele.

*Ordem sugerida: depois de [#2](https://github.com/pedroiff0/curricularizacao-poo/issues/2).*

**Atributos**

- `inicio`: `LocalDate`
- `fim`: `LocalDate`
- `valorLitro`: `BigDecimal`

**Relacionamentos que a classe guarda**

- `List<Contracheque>` contracheques: os emitidos no período.

**Construtor** `PeriodoPagamento(LocalDate inicio, LocalDate fim, BigDecimal valorLitro)`

Começa sem contracheques.

**Métodos**

| Método | Retorno | O que faz | Issue |
| --- | --- | --- | --- |
| `contem(LocalDate data)` | `boolean` | Verdadeiro se a data está entre `inicio` e `fim`, incluindo os dois. | [#14](https://github.com/pedroiff0/curricularizacao-poo/issues/14) |
| `adicionarContracheque(Contracheque c)` | `void` | Inclui o contracheque. | [#14](https://github.com/pedroiff0/curricularizacao-poo/issues/14) |

**Regras de validação**

| Operação | Condição inválida | Exceção |
| --- | --- | --- |
| construtor | datas nulas ou `fim` antes de `inicio` | `DadoInvalidoException` |
| construtor | `valorLitro` nulo ou menor ou igual a zero | `DadoInvalidoException` |

## Classe Contracheque

Issue [#15](https://github.com/pedroiff0/curricularizacao-poo/issues/15). Pagamento de um cooperado em um período. Total e valor são calculados, não guardados.

*Ordem sugerida: depois de [#4](https://github.com/pedroiff0/curricularizacao-poo/issues/4), [#14](https://github.com/pedroiff0/curricularizacao-poo/issues/14).*

**Relacionamentos que a classe guarda**

- `Cooperado` cooperado: quem recebe.
- `PeriodoPagamento` periodo: o período pago.
- `List<ContrachequeColeta>` itens: as coletas pagas; só existem dentro do contracheque.

**Construtor** `Contracheque(Cooperado cooperado, PeriodoPagamento periodo)`

Registra-se com `cooperado.adicionarContracheque(this)` e `periodo.adicionarContracheque(this)`.

**Métodos**

| Método | Retorno | O que faz | Issue |
| --- | --- | --- | --- |
| `adicionarItem(Coleta coleta)` | `ContrachequeColeta` | Cria um `ContrachequeColeta`, guarda e devolve. | [#26](https://github.com/pedroiff0/curricularizacao-poo/issues/26) |
| `totalLitros()` | `BigDecimal` | Soma `getLitros()` dos itens. | [#26](https://github.com/pedroiff0/curricularizacao-poo/issues/26) |
| `valorTotal()` | `BigDecimal` | `totalLitros()` multiplicado pelo `valorLitro` do período. | [#26](https://github.com/pedroiff0/curricularizacao-poo/issues/26) |

**Regras de validação**

| Operação | Condição inválida | Exceção |
| --- | --- | --- |
| construtor | cooperado ou período nulo | `DadoInvalidoException` |
| `adicionarItem` | coleta de ponto de outro cooperado, fora do período, já incluída em algum contracheque do cooperado ou sem situação `ANALISADA` | `OperacaoNaoPermitidaException` |

## Classe ContrachequeColeta

Issue [#16](https://github.com/pedroiff0/curricularizacao-poo/issues/16). Item do contracheque: liga um contracheque a uma coleta.

*Ordem sugerida: depois de [#15](https://github.com/pedroiff0/curricularizacao-poo/issues/15), [#9](https://github.com/pedroiff0/curricularizacao-poo/issues/9).*

**Relacionamentos que a classe guarda**

- `Contracheque` contracheque: o pagamento.
- `Coleta` coleta: a coleta paga.

**Construtor** `ContrachequeColeta(Contracheque contracheque, Coleta coleta)`

Recebe os dois objetos.

**Métodos**

| Método | Retorno | O que faz | Issue |
| --- | --- | --- | --- |
| `getLitros()` | `BigDecimal` | Devolve os litros da coleta. | [#16](https://github.com/pedroiff0/curricularizacao-poo/issues/16) |

**Regras de validação**

| Operação | Condição inválida | Exceção |
| --- | --- | --- |
| construtor | contracheque ou coleta nulos, coleta sem litros | `DadoInvalidoException` |

## Exemplo de uso

Serve para testar a sua parte na classe `App` (não precisa enviar o teste).

```java
EmpresaTerceirizada empresa = new EmpresaTerceirizada("Transportes X", "12345678000190");
Carreteiro carreteiro = new Carreteiro("José", "22999990000", null, "C01", empresa);
Cooperado cooperado = new Cooperado("Maria", "22988880000", null, "1001");
Linha linha = new Linha("L1", "Linha do Norte", "azul");
PontoDeColeta ponto = new PontoDeColeta("P1", "Sítio Boa Vista", "Zona rural", "Bom Jesus", "RJ", 1, cooperado, linha);

Coleta coleta = new Coleta(ponto);
coleta.registrar(carreteiro, new BigDecimal("120.5"), new BigDecimal("34"), true, null);
coleta.lancar();
coleta.analisar(new Analise(coleta, true, new BigDecimal("120.5"), null));

PeriodoPagamento periodo = new PeriodoPagamento(LocalDate.now().withDayOfMonth(1),
        LocalDate.now().plusMonths(1), new BigDecimal("2.50"));
Contracheque contracheque = new Contracheque(cooperado, periodo);
contracheque.adicionarItem(coleta);
System.out.println(contracheque.valorTotal()); // 301.250
coleta.pagar();
```

O `main` precisa declarar `throws CavilException` ou usar `try-catch`.

## Persistência (opcional)

Ninguém é obrigado. Usa JDBC e o padrão DAO, como visto em aula. Veja o [diagrama](Modelos#persistência-opcional).

| Issue | Classes |
| --- | --- |
| [#17](https://github.com/pedroiff0/curricularizacao-poo/issues/17) | `ConexaoBanco` e a interface `Dao<T>` |
| [#18](https://github.com/pedroiff0/curricularizacao-poo/issues/18) | `CooperadoDao`, `CarreteiroDao`, `EmpresaTerceirizadaDao`, `AdvertenciaDao` |
| [#19](https://github.com/pedroiff0/curricularizacao-poo/issues/19) | `LinhaDao`, `PontoDeColetaDao`, `ColetaDao`, `AnaliseDao`, `JustificativaNaoColetaDao`, `SocorroDao` |
| [#20](https://github.com/pedroiff0/curricularizacao-poo/issues/20) | `PeriodoPagamentoDao`, `ContrachequeDao`, `ContrachequeColetaDao` |

```java
public interface Dao<T> {
    void inserir(T obj) throws SQLException;
    void atualizar(T obj) throws SQLException;
    void remover(long id) throws SQLException;
    T buscarPorId(long id) throws SQLException;
    List<T> listar() throws SQLException;
}
```

- `ConexaoBanco.abrir()` é `static` e devolve `java.sql.Connection`. Leia URL, usuário e senha de um `db.properties` local, que o Git ignora. **Nunca envie senha.**
- Use `PreparedStatement` e `try-with-resources`.
- Só a classe persistida precisa de um identificador: acrescente `private long id` com `get` e `set` nela.
- Driver: o JDBC visto em aula. Como o DER é MySQL, baixe o MySQL Connector/J, coloque em `lib/` e adicione em `Build Path`. O `.jar` é ignorado pelo Git; **não faça commit da mudança no `.classpath`**.

**Tabelas.** O [DER](Modelos#der-mysql-workbench) tem as de pessoa, cooperado, carreteiro, empresa terceirizada, advertência, linha, ponto de coleta, coleta, motivo de não coleta e socorro. As quatro abaixo não estão no DER; quem fizer o DAO cria a tabela:

| Tabela | Colunas |
| --- | --- |
| `analise` | id, coleta_id, data_hora, alizarol_laboratorio, litros_conferidos, observacao |
| `periodo_pagamento` | id, inicio, fim, valor_litro |
| `contracheque` | id, cooperado_id, periodo_pagamento_id |
| `contracheque_coleta` | id, contracheque_id, coleta_id |

## O que fica fora

Veículo, rota, viagem, tanque e visita estão no DER, mas não no enunciado. Chaves estrangeiras e campos de sincronização não viram atributos.

Achou um problema ou algo que falta? [Abra uma issue](https://github.com/pedroiff0/curricularizacao-poo/issues/new/choose).
