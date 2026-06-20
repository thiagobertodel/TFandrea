# Shark Hub - Sistema de Gestão de Startups e Investimentos

Trabalho Final - Fundamentos de Programação
Escola Politécnica - PUCRS

## Integrantes

- Thiago Maria Rodrigues — Matrícula: 26105073
- Eduardo Madke Ribeiro — Matrícula: 26106457

## Descrição da aplicação

O Shark Hub é um sistema de linha de comando desenvolvido em Java para
gerenciamento de startups, investidores, pitches e rodadas de investimento, inspirado
em programas como Shark Tank.

O sistema permite:

- Cadastrar investidores (com validação de e-mail duplicado).
- Cadastrar startups e associá-las a um investidor principal.
- Adicionar pitches (apresentações) a uma startup, com notas de inovação e potencial
  de mercado.
- Registrar investimentos (aportes financeiros) em startups.
- Consultar dados completos de uma startup (dados, investidor, pitches e investimentos).
- Consultar todos os investidores cadastrados e as startups associadas a cada um.
- Consultar todos os investimentos realizados no sistema.
- Calcular o *valuation* (valor total captado) de uma startup.
- Exibir o ranking de startups com base no **Índice de Potencial de Unicornização (IPU)**,
  a funcionalidade inovadora do sistema.

Todos os dados são armazenados em **vetores de objetos** (sem uso de `ArrayList` ou
outras estruturas dinâmicas da biblioteca padrão), conforme exigido pelo enunciado.

### Arquitetura do sistema

| Classe         | Responsabilidade                                                        |
|----------------|---------------------------------------------------------------------------|
| `Investidor`   | Modelo de dados do investidor.                                           |
| `Startup`      | Modelo de dados da startup; mantém vetores internos de pitches e investimentos. |
| `Pitch`        | Modelo de dados do pitch; calcula a nota média.                          |
| `Investimento` | Modelo de dados de um aporte financeiro.                                 |
| `Valuation`    | Calcula o valor total captado por uma startup.                          |
| `ShakHub`      | Classe de gerência: mantém os vetores principais do sistema, cadastra, valida, consulta e calcula o IPU/ranking. |
| `Main`         | Apresenta o menu interativo e direciona as chamadas para `ShakHub`.      |

### Índice de Potencial de Unicornização (IPU) — funcionalidade inovadora

O enunciado define as faixas de classificação do IPU, mas não especifica a fórmula de
cálculo da pontuação. A fórmula adotada neste projeto foi:

```
IPU = (média das notas de todos os pitches da startup) × 10  +  (valor total captado / 1000)
```

**Justificativa:** a média das notas de pitch (0 a 10) é multiplicada por 10, gerando
uma pontuação base de até 100 pontos — refletindo a qualidade da proposta da startup.
A cada R$ 1.000,00 captados em investimentos, a startup ganha 1 ponto adicional de
bônus, refletindo a confiança do mercado investidor. Essa combinação faz com que tanto
a qualidade do pitch quanto o volume de captação influenciem a classificação final,
de forma proporcional às faixas definidas no enunciado (até 100 / 101 a 250 / 251 a
500 / acima de 500).

A funcionalidade está totalmente integrada ao sistema: o IPU é recalculado
dinamicamente a cada consulta, com base nos pitches e investimentos cadastrados em
tempo real, e é utilizado tanto no ranking (opção 9) quanto no menu de indicadores
(opção 10), que também exibe a startup mais promissora, a startup com maior volume de
investimentos e o investidor com maior valor investido.

## Como compilar e executar

```bash
cd src
javac *.java
java Main
```

## Fontes utilizadas para elaboração do programa

- Documentação oficial do Java (`java.time.LocalDate`, `java.time.Period`,
  `java.util.Scanner`): https://docs.oracle.com/en/java/javase/21/docs/api/
- Material da disciplina de Fundamentos de Programação (slides e exercícios de aula).
- Assistente de IA Claude e Chat GPT.

## Lições aprendidas durante o desenvolvimento


- Modelagem de relacionamentos entre classes (ex.: `Startup` referenciando `Investidor`,
  `Pitch` e `Investimento` referenciando `Startup`) sem o uso de coleções dinâmicas.
- Importância de validar dados de entrada (e-mail duplicado, datas, valores numéricos)
  antes de persistir nos vetores.
- Cálculo de indicadores derivados (tempo de existência, nota média, valuation, IPU) a
  partir de dados armazenados em vetores, percorrendo-os manualmente.

## Dificuldades encontradas


- Definir uma fórmula de cálculo para o IPU, já que o enunciado não especifica como a
  pontuação deve ser obtida a partir dos indicadores de desempenho.
- Lidar com entradas inválidas do usuário (texto onde se espera número, datas fora do
  formato) sem que o programa encerre com erro.
- Gerenciar o tamanho fixo dos vetores e evitar erros de índice fora dos limites.

## Como as dificuldades foram superadas


- A fórmula do IPU foi definida combinando a nota média dos pitches (qualidade da
  proposta) com o valor captado (confiança do mercado), de forma a refletir
  coerentemente as faixas de classificação propostas no enunciado.
- A leitura de dados foi centralizada em métodos auxiliares (`lerInteiro`, `lerDouble`,
  `lerTexto`) que tratam exceções de formatação (`NumberFormatException`) e solicitam
  nova entrada ao usuário em caso de erro.
- Os vetores foram dimensionados com uma capacidade máxima fixa, e todos os métodos de
  inserção verificam o espaço disponível antes de adicionar um novo elemento,
  retornando mensagem de erro adequada quando a capacidade é atingida.

## Uso de Inteligência Artificial

**Ferramenta utilizada:** Claude (Anthropic) e Chat GPT (Open AI)

**Objetivo de utilização:** apoio na estruturação inicial do código (organização das
classes), da
lógica de validação de entradas e da fórmula da funcionalidade inovadora (IPU), além de
testes de compilação e execução para garantir ausência de erros.

**Principais prompts utilizados:**

- Solicitação de definição de uma fórmula para o cálculo do IPU, já que o enunciado não
  especifica como a pontuação deve ser obtida.
- Solicitação de testes do sistema com diferentes entradas, incluindo casos de erro
  (e-mail duplicado, IDs inexistentes, valores inválidos), para garantir execução sem
  falhas.

**Principais respostas obtidas:** o assistente sugeriu a estrutura de classes
apresentada neste README, propôs a fórmula
do IPU descrita na seção correspondente, e validou a compilação e execução do programa
com diversos cenários de teste antes da entrega.

**Reflexão sobre a utilização da IA no desenvolvimento do trabalho:**

> Nós conseguimos utilizar a IA mais como consulta para coisas novas em que nós nao tinhamos experiencia, 
> como a questao do calculo do IPU e além disso utilizamos para garantir a utilizacao do codigo sem
> nenhum erro de compilação. Porém notamos que a IA por automatico, ja quer fazer o trabalho por inteiro 
> e não auxiliar em pequenas partes do projeto, por isso tivemos o controle total 
> sobre tudo que estava acontecendo e com a devida conciencia do uso de IA par aprendizado e não como uma "muleta".
