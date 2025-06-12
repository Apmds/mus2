# Tema: Linguagem Mus2

## Autores
[Thiago Vicente (121497)](https://github.com/ThiagoAVicente)

[Alexandre Andrade (119279)](https://github.com/Alexandre-A)

[Miguel Neto (119302)](https://github.com/alxmra)

[António Santos (119139)](https://github.com/Apmds)

[André Ferreira (119061)](https://github.com/FerreirAndree)

[João Pereira (120010)](https://github.com/JPSP9547)


## *Links:*
[Ambiente ciber rato](https://github.com/iris-ua/ciberRatoTools)

[Precedência cpp ](https://en.cppreference.com/w/cpp/language/operator_precedence)

# Mus2 Specification Checklist

## Nı́vel mı́nimo

- [x] Deve implementar o conceito de comportamento, tal como apresentado acima, nomeadamente:
  - [x] definição de comportamentos (`behavior .. end`), que podem ter entradas (`input`);
  - [x] definição do comportamento principal (`agent .. end`), que não contém entradas;
  - [x] implementação do comportamento interno (`connect`);
  - [x] invocação de comportamentos (`run`), com atribuição de valores às entradas (`with`), se as houver.

- [x] Deve suportar a instanciação de variáveis (`var`), de constantes (`const`) e de literais dos tipos:
  - [x] integer – número inteiro;
  - [x] real – número real;
  - [x] angle – número real representando um ângulo, com gama dinâmica no intervalo ] − 180, +180];
  - [x] string – sequência de caracteres entre aspas.

- [x] Deve suportar expressões, nomeadamente:
  - [x] expressões aritméticas, aplicáveis aos tipos `integer`, `real` e `angle`, com os operadores e as precedências habituais;
  - [x] operadores de conversão entre os tipos `integer`, `real`, `angle` e `string` (por exemplo, `real("10.1")`);
  - [x] aceitar a construção gramatical `read`, que permite ler uma string do standard input.

- [x] A escrita no standard input é feito através da instrução `print`, que:
  - [x] deve ser aplicável a todos os tipos suportados.

- [x] Deve ter suporte a ações sobre o robô, nomeadamente:
  - [x] aceitar as ações de locomoção `speed`, `twist`, `rotate` e `stop`, incluindo os modificadores sufixos que lhes são aplicáveis;
  - [x] aceitar a ação de manipulação de leds (`turn`);
  - [x] aceitar a ação nula (`wait`).

- [x] O acesso às leituras dos sensores é feito através do operador sufixo `sense`:
  - [x] a este nı́vel, deve suportar a aplicação de `sense` aos sensores de farol (`beacon`) e à bússola (`compass`), ambos do tipo ângulo.

- [x] Deve estar dotada de mecanismos que permitam ao agente ter conhecimento parcial ou total do cenário de atuação. No nı́vel mı́nimo, isso significa:
  - [x] possuir o tipo de dados `scene`, que permite armazenar a descrição de um cenário;
  - [x] permitir o carregamento (`load`) da descrição de um cenário, usando a linguagem secundária CiberRatoScene, cujo parsing é feito em tempo de execução;
  - [x] dotar a instrução `print` de capacidade de imprimir uma expressão do tipo `scene`.

## Nı́vel desejável

- [x] Deve expandir a implementação do conceito de comportamento de nı́vel mı́nimo, nomeadamente:
  - [x] permitir que as entradas possam ter valores por defeito;
  - [x] permitir que as entradas do comportamento interno (`connect`) tenham valores por defeito.

- [x] Deve expandir o suporte à instanciação de variáveis (`var`), de constantes (`const`) e de literais de nı́vel mı́nimo aos tipos:
  - [x] boolean – valor booleano, com os literais `true` e `false`;
  - [x] point – contendo um par de números reais, acedidos individualmente pelos campos `x` e `y`, e usado para representar pontos e vetores;
  - [x] pose – contendo um triplo de números reais, representando uma pose, acedidos parcialmente pelos campos `x` e `y`, ambos do tipo `real` e `h` (de heading), do tipo `angle`, podendo ainda ser acedido pelo campo `position` (correspondendo ao par `x`, `y`), do tipo `point`;
  - [x] list of .. – listas de qualquer tipo, incluindo listas.

- [x] Deve expandir o suporte de expressões de nı́vel mı́nimo, nomeadamente:
  - [x] expressões booleanas, aplicável ao tipo `boolean`, incluindo os operadores relacionais e os operadores lógicos, com as precedências habituais;
  - [x] aceitar a construção gramatical `alias`, que permite atribuir um pseudónimo a uma expressão;
  - [x] aceitar o operador `.` para acesso aos campos de expressões compostos, como é o caso do `point`, e com a precedência habitual;
  - [x] aceitar expressões aritméticas envolvendo o tipo de dados `point`;
  - [x] aceitar o operador binário `<->`, representando um número real correspondente à distância euclidiana entre dois pontos;
  - [x] aceitar o operador unário prefixo `atan`, aplicável a uma grandeza do tipo `point` e representando um ângulo correspondente ao ângulo do ponto relativamente ao semieixo positivo dos X (vulgo, arco tangente);
  - [x] aceitar o operador binário `+` aplicável a `strings`.

- [x] Deve expandir o suporte da instrução `print` de modo a:
  - [x] ser aplicável a expressões dos tipos `point` e `pose`;
  - [x] ser aplicável a expressões do tipo `list of`;
  - [x] aceitar listas de expressões.

- [x] Deve conter instruções de controlo de fluxo, nomeadamente:
  - [x] a instrução repetitiva `while .. end`;
  - [x] a instrução condicional `if .. end`;
  - [x] a instrução repetitiva `for each .. in`, que permite iterar sobre os elementos de uma lista.

- [x] Deve expandir a aplicação do operador `sense`, de modo a:
  - [x] incluir os sensores de área-alvo (`target`), que devolvem um valor booleano,
  - [x] o sensor de chão (`floor`), que devolve um número inteiro,
  - [x] o sensor de GPS (`GPS`), que devolve um ponto,
  - [x] os sensores de obstáculos (`infrared`), que devolvem um número real,
  - [x] e o sensor de colisões (`bumper`), que devolve um valor booleano;
  - [x] incluir os sensores de leds, para se saber o seu estado.

- [x] Considerando que o suporte a listas foi implementado, deve expandir os mecanismos de manipulação de cenários, nomeadamente:
  - [x] permitindo a iteração sobre a lista de paredes, a lista de faróis, a lista de área-alvo e a lista de pontos de partida, que uma instância do tipo `scene` pode conter;
  - [x] permitindo iterar sobre a lista de cantos (`corners`) que cada parede tem.

## Nı́vel avançado

- [ ] Deve expandir a implementação do conceito de comportamento de nı́vel desejável, nomeadamente:
  - [ ] permitir que os comportamentos possam ter saídas (`output`) e definir e implementar uma abordagem para aceder aos valores das saídas após a invocação de um comportamento;
  - [ ] introduzir os tipos de dados `behavior`, `sensor`, `led`, `action`.

- [ ] Deve expandir o suporte à instanciação de variáveis (`var`), de constantes (`const`) e de literais de nı́vel desejável aos tipos:
  - [ ] velocity – contendo um par de números reais, que podem ser vistos segundo duas perspetivas:
    - [ ] a velocidade tangencial individual de cada roda, acedidas individualmente pelas componentes `left` e `right`;
    - [ ] uma velocidade tangencial e uma velocidade angular, acedidas individualmente pelas componentes `tangential` e `angular`.

- [ ] Deve expandir o suporte de expressões de nı́vel desejável, nomeadamente:
  - [ ] aceitar expressões aritméticas envolvendo o tipo de dados `pose`;
  - [ ] aceitar expressões aritméticas envolvendo o tipo de dados `velocity`;
  - [ ] expandir o âmbito da construção `read` (por exemplo, para `read key`), de modo a permitir a leitura de teclas, sem necessidade de carregar no ENTER;
  - [ ] permitir o acesso a opções dadas na linha de comando.

- [ ] Deve expandir o âmbito da instrução `print` de modo a:
  - [ ] ser aplicável a expressões do tipo `velocity`;
  - [ ] aceitar saída formatada.

- [ ] Deve expandir o suporte a ações, nomeadamente:
  - [ ] aceitar a ação de locomoção `move` aplicável a uma expressão do tipo `velocity`.

- [ ] Deve expandir os mecanismos suportados para a manipulação de cenários, nomeadamente:
  - [ ] permitir a construção de cenários;
  - [ ] permitir a exportação de cenários em formatos predefinidos.


## Extra [ ]
... escrever o que foi adicionado
