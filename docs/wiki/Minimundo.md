# Sistema de Coleta de Leite da CAVIL

A CAVIL, uma cooperativa de leite, deseja organizar a coleta do leite dos seus produtores, desde o tanque até o pagamento. Esta página é para todos, inclusive para quem não foi à entrevista.

## Cooperado

O produtor de leite é um cooperado. Ele guarda o leite em tanques que ficam nos pontos de coleta, e um tanque pode ser usado por um ou mais cooperados. O cooperado é identificado pela matrícula e recebe pelo leite que entrega.

Leite estragado ou manipulação de volume geram advertência. Na terceira, o cooperado é desligado.

## Ponto de coleta e linha

Cada ponto de coleta pertence a uma linha, que define a ordem das visitas. As linhas são agrupadas em rotas.

## Carreteiro e empresa terceirizada

O carreteiro é o motorista que recolhe o leite. Ele é funcionário de uma empresa terceirizada, que também fornece os veículos.

## Coleta

A coleta acontece a cada 48 horas. O produtor avisa que o leite está pronto e o Controle monta a viagem, com rota, carreteiro, veículo e ordem das visitas.

Em cada tanque, o carreteiro mede o volume na régua do produtor e faz o teste de Alizarol. Se o teste acusar leite estragado, ele fotografa o resultado. O registro é feito em um aplicativo que funciona sem conexão e envia os dados quando houver rede.

O carreteiro não altera um lançamento errado: ele avisa a CAVIL, que corrige.

## Não coleta

Se não houver coleta, o carreteiro informa o motivo: porteira fechada, leite não pronto, acesso impossível ou outro.

## Socorro

Se o carreteiro não puder continuar, ele pede socorro. Outro carreteiro assume os pontos que faltam, e a coleta é transferida integralmente para ele.

## Análise

Na sede, o laboratório analisa o leite, compara o resultado com o Alizarol de campo e confere a quantidade. O leite perdido é descontado do contracheque da empresa do carreteiro.

## Contracheque e período de pagamento

No fechamento de cada período, o financeiro emite o contracheque de cada cooperado, calculado pela litragem entregue e pelo preço do litro.

## Regras de negócio

Os diagramas citam as regras pelo código. Elas servem para entender o domínio; o que cada um implementa está na sua issue.

| Código | Regra |
| --- | --- |
| RN01 | A coleta é feita a cada 48 horas, obrigatoriamente |
| RN02 | O volume registrado é o lido na régua do cooperado |
| RN03 | O carreteiro faz o teste de Alizarol em toda coleta |
| RN04 | Se o Alizarol acusar leite estragado, o carreteiro tira foto do resultado |
| RN05 | Se não houver coleta, o carreteiro deve informar o motivo |
| RN06 | Sem justificativa, a CAVIL confronta o carreteiro (hipótese, não confirmada) |
| RN07 | O leite perdido é descontado do contracheque da empresa do carreteiro |
| RN08 | Socorro: outro carreteiro assume um ou mais pontos; a coleta é transferida integralmente, descontada de quem não completou e somada a quem assumiu |
| RN09 | Na sede, o laboratório compara a análise com o Alizarol feito pelo carreteiro e confere a quantidade |
| RN10 | O fechamento só ocorre quando o relatório está concluído e o contracheque foi feito e entregue |
| RN11 | O contracheque usa a precificação da litragem e o valor da corretora |
| RN12 | Se os dados não batem, não há como identificar o cooperado; o carreteiro separa o leite em recipientes |
| RN13 | O cooperado é advertido se o leite estiver estragado ou se tentar manipular o volume; na 3ª advertência é desligado |
| RN14 | O aplicativo funciona sem conexão e envia os dados quando houver rede |
| RN15 | O carreteiro não altera um lançamento errado; avisa a CAVIL, que corrige |
| RN16 | A rota é montada por demanda, sem cronograma fixo |

## Quem usa o sistema

| Quem | O que faz |
| --- | --- |
| Cooperado | avisa que o leite está pronto |
| Empresa terceirizada | emprega os carreteiros e fornece veículos |
| Carreteiro | coleta, mede, testa e registra |
| Controle | monta rotas e viagens e trata desligamentos |
| Técnico | faz os cadastros, acompanha as coletas e adverte |
| Laboratório | analisa o leite |
| Financeiro | emite o contracheque |

## Próximo passo

Veja os [Modelos](Modelos) e a descrição de [classes, atributos e métodos](Modelo-de-dados).
