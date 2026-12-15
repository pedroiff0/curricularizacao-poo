# Modelos

- [Diagrama de classes](#diagrama-de-classes): o que você implementa, com a [persistência](#persistência-opcional)
- [DER](#der-mysql-workbench) e [das tabelas às classes](#do-der-às-classes)
- [Análise do negócio](#análise-do-negócio): casos de uso, atividades, estados e sequência


## DER (MySQL Workbench)

![DER da CAVIL](imagens/der-cavil.png)

[DER em PDF](https://github.com/pedroiff0/curricularizacao-poo/blob/main/docs/modelos/der-cavil.pdf), para ampliar.

## Do DER às classes

O DER modela o banco; o trabalho pede um modelo orientado a objetos das entidades do enunciado. Por isso nem toda tabela vira classe.

| Classe | Tabelas do DER | Observação |
| --- | --- | --- |
| `Pessoa` | `pessoa` | superclasse |
| `Cooperado` | `cooperado` | herda de `Pessoa` |
| `Carreteiro` | `carreteiro` | herda de `Pessoa` |
| `EmpresaTerceirizada` | `empresa_terceirizada` | |
| `Linha` | `linha` | |
| `PontoDeColeta` | `ponto_de_coleta` | |
| `Coleta` | `coleta`, `coleta_cooperado` | |
| `Socorro` | `socorro` | |
| `Advertencia` | `advertencia` | |
| `JustificativaNaoColeta` | `motivo_nao_coleta` e campos de `coleta` | sem tabela própria no DER |
| `Analise` | | sem tabela no DER; vem do enunciado |
| `PeriodoPagamento` | | sem tabela no DER; vem do enunciado |
| `Contracheque` | | sem tabela no DER; vem do enunciado |
| `ContrachequeColeta` | | sem tabela no DER; vem do enunciado |

Ficam fora do trabalho: `veiculo`, `compartimento_tanque`, `tanque`, `tanque_cooperado`, `rota`, `grupo_rota`, `viagem`, `visita_programada`, `aviso_prontidao`, `solicitacao_correcao` e as views.

## Diagrama de classes

É a referência da implementação, no pacote `cavil`. A descrição de cada classe está em [Classes, atributos e métodos](Modelo-de-dados). Clique na imagem para ampliar.

### Visão geral

![Visão geral](imagens/classes-visao-geral.png)

### Pessoas e advertências

![Pessoas e advertências](imagens/classes-pessoas.png)

### Linha, ponto e coleta

![Linha, ponto e coleta](imagens/classes-coleta.png)

### Pagamento

![Pagamento](imagens/classes-pagamento.png)

### Exceções

![Exceções](imagens/classes-excecoes.png)

### Como ler

- `-` é privado e `+` é público; `[0..1]` pode ficar vazio; o nome em itálico é classe abstrata.
- Todo atributo tem getter. Só crie setter se a sua classe precisar; prefira os métodos do diagrama.
- A linha entre duas classes é um relacionamento: a classe guarda o objeto ou a lista, mesmo que o atributo não apareça na caixa.
- Losango cheio: a parte não existe sem o todo. Losango vazio: agregação.

### Persistência (opcional)

![Persistência](imagens/classes-persistencia.png)

Todos os DAOs implementam `Dao<T>` com o tipo da própria classe, por exemplo `CooperadoDao implements Dao<Cooperado>`.

### Onde está cada issue de comportamento

| Issue | Métodos no diagrama |
| --- | --- |
| #22 Situação e foto | `Coleta.registrar`, `lancar`, `analisar`, `pagar` |
| #23 Não coleta | `Coleta.naoColetar` |
| #24 Socorro | `Coleta.transferirPara`, `Socorro.transferirColetas` |
| #25 Análise | `Analise.divergeAlizarol`, `divergeLitros` |
| #26 Contracheque | `Contracheque.adicionarItem`, `totalLitros`, `valorTotal` |
| #27 Advertência | `Cooperado.advertir`, `desligar` |

## Análise do negócio

Diagramas feitos no levantamento da CAVIL, para entender o domínio. Não são o que se implementa: neles, "Produtor" é o `Cooperado` e "(hip.)" marca hipótese ainda não confirmada.

### Casos de uso de negócio

![Casos de uso de negócio](imagens/casos-de-uso.png)

### Sequência: coletar leite

![Sequência: coletar leite](imagens/sequencia-coletar-leite.png)

### Atividade: coletar leite

![Atividade: coletar leite](imagens/atividade-coletar-leite.png)

### Atividade: tratar não coleta

![Atividade: tratar não coleta](imagens/atividade-nao-coleta.png)

### Atividade: pedir socorro

![Atividade: pedir socorro](imagens/atividade-socorro.png)

### Atividade: lançar e analisar leite

![Atividade: lançar e analisar leite](imagens/atividade-analisar-leite.png)

### Atividade: pagar produtor

![Atividade: pagar produtor](imagens/atividade-pagar.png)

### Atividade: advertir e desligar

![Atividade: advertir e desligar](imagens/atividade-advertir.png)

### Estados da coleta

![Estados da coleta](imagens/estados-coleta.png)

### Estados do cooperado

![Estados do cooperado](imagens/estados-cooperado.png)
