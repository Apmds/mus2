context:

Objetivos
O objetivo geral deste trabalho é a criação de um ambiente de programação (linguagens mais ferramentas de compilação) que permita a criação de programas numa linguagem de programação genérica (Java, C++, Python, ...) que, quando executados, comandem o movimento de um robô no ambiente de simulação robótico CiberRato. Estes programas são frequentemente designados de agentes robóticos.

Na figura 1, apresenta-se um exemplo de cenário onde o robô virtual tem de navegar (lado esquerdo) e uma ilustração do corpo do robô virtual implementado pelo simulador (lado direito). O robô tem uma forma circular, com duas rodas colocadas em posições diametralmente opostas, vários dispositivos sensoriais e 3 leds de sinalização. As duas rodas são comandadas por motores independentes, dotando o robô de um sistema de locomoção diferencial. Para mais informação sobre o ambiente de programação CiberRato consulte a sua página no GitHub (https://github.com/iris-ua/ciberRatoTools).




Figura 1: Alguns aspetos do ambiente de simulação CiberRato: exemplo de mapa (labirinto) onde o robô tem de navegar
(lado esquerdo); corpo do robô virtual implementado pelo simulador (lado direito).


A concretização do objetivo geral deste projeto pode ser decomposto em:

• Definição da linguagem principal Mus2, associado a ficheiros com a extensão mus, que permita programar o comportamento do agente robótico. O resultado desta tarefa é a descrição em ANTLR de uma gramática que capte adequadamente a natureza sintática de descrições em Mus2.
• Construção de um analisador semântico que detete e sinalize erros de descrição Mus2 que escapam à
  análise sintática. Compete a este analisador verificar se as variáveis são declaradas adequadamente an-
  tes de serem utilizadas, se há repetições de identificadores na declarações de variáveis, se as atribuições
  e operações são válidas, etc. O resultado desta tarefa é o código fonte (visitor ), na linguagem Java,
  do analisador semântico desenvolvido, assim como a sua adequada invocação no programa principal.
• Construção de um compilador que permite transformar uma descrição Mus2 num programa equivalente
  na linguagem destino escolhida. Este programa deverá, quando executado, interagir adequadamente
  com o simulador do ambiente CiberRato. Encoraja-se e valoriza-se o uso de string templates. O
  resultado desta tarefa é o código fonte do compilador (visitor, outro que não o do analisador semântico),
  na linguagem Java, assim como a sua adequada invocação no programa principal, além do ficheiro com
  os string templates utilizados.
• Normalmente, o agente nada conhece antecipadamente sobre o cenário onde vai atuar. No entanto,
  há desafios nos quais lhe é fornecido parte ou a totalidade dos elementos do cenário. Pretende-se
  por isso que a linguagem principal permita o carregamento, em tempo de execução, de descrições


                                                          1
   do cenário. Em concreto, pretende-se a definição de uma linguagem secundária, aqui designada por
   CiberRatoScene, associado a ficheiros com a extensão crs, que fornecem tais descrições. O resul-
   tado desta tarefa é a gramática (ANTLR) da linguagem CiberRatoScene, o interpretador (visitor )
   que permite fazer o parsing de descrições CiberRatoScene, o suporte na linguagem Mus2 que per-
   mite invocar este interpretador e exemplos ilustrando a sua utilização. Note que este interpretador tem
   de ser desenvolvido na linguagem destino e não na linguagem de trabalho, uma vez que a interpretação
   será feita em tempo de execução (runtime).


Caracterı́sticas da solução
A linguagem Mus2 assenta no conceito de comportamento ( behavior ), correspondendo a algo que o
agente sabe fazer. Os comportamentos podem ser criados e depois executados. Um comportamento pode
executar outros comportamentos. Há um comportamento predefinido, designado connect , que estabelece
a conexão com o simulador. Há um comportamento principal, designado agent .
As caracterı́sticas que a solução pode contemplar estão distribuı́das por 3 nı́veis, cada uma deles cobrindo
os aspetos referidos acima (gramática, verificação semântica, geração de código e linguagem secundária).

• Nı́vel mı́nimo – primeiro patamar de caracterı́sticas que a solução deve implementar.
• Nı́vel desejável – caracterı́sticas adicionais às de nı́vel mı́nimo que a solução deve desejavelmente
  implementar. Este nı́vel apenas é considerado para avaliação se a totalidade das caracterı́sticas do
  nı́vel mı́nimo tiverem sido implementadas.
• Nı́vel avançado – caracterı́sticas adicionais às de nı́vel desejável, não necessariamente previstas na
  proposta, mas que sejam pertinentes e de excelência para a linguagem Mus2, que a solução pode
  implementar. Este nı́vel apenas é considerado para avaliação se a totalidade das caracterı́sticas dos
  nı́veis mı́nimo e desejável tiverem sido implementadas.


## Nı́vel mı́nimo

Enumeram-se a seguir as caracterı́sticas que uma descrição Mus2 de nı́vel mı́nimo pode incorporar. Os
ficheiros min-*.mus representam descrições Mus2 do nı́vel mı́nimo. Os ficheiros min-*.crs representam
descrições CiberRatoScene do nı́vel mı́nimo. Possuem comentários que ajudam a compreender o
significado das construções gramaticais usadas.

1. Deve implementar o conceito de comportamento, tal como apresentado acima, nomeadamente:

 1.1. definição de comportamentos ( behavior .. end ), que podem ter entradas ( input );
 1.2. definição do comportamento principal ( agent .. end ), que não contém entradas;
 1.3. implementação do comportamento interno ( connect );
 1.4. invocação de comportamentos ( run ), com atribuição de valores às entradas ( with ), se as houver.

2. Deve suportar a instanciação de variáveis ( var ), de constantes ( const ) e de literais dos tipos:

 2.1. integer – número inteiro;
 2.2. real – número real;
 2.3. angle – número real representando um ângulo, com gama dinâmica no intervalo ] − 180, +180];
 2.4. string – sequência de caracteres entre aspas.

3. Deve suportar expressões, nomeadamente:

 3.1. expressões aritméticas, aplicáveis aos tipos integer , real e angle , com os operadores e as pre-
      cedências habituais;
 3.2. operadores de conversão entre os tipos integer , real , angle e string (por exemplo, real(”10.1”));
 3.3. aceitar a construção gramatical read , que permite ler uma string do standard input.


                                                       2
4. A escrita no standard input é feito através da instrução print , que:

 4.1. deve ser aplicável a todos os tipos suportados.

5. Deve ter suporte a ações sobre o robô, nomeadamente:

 5.1. aceitar as ações de locomoção speed , twist , rotate e stop , incluindo os modificadores sufixos que
      lhes são aplicáveis;
 5.2. aceitar a ação de manipulação de leds ( turn );
 5.3. aceitar a ação nula ( wait ).

6. O acesso às leituras dos sensores é feito através do operador sufixo sense :

 6.1. a este nı́vel, deve suportar a aplicação de sense aos sensores de farol ( beacon ) e à bússola ( compass ),
      ambos do tipo ângulo.

7. Deve estar dotada de mecanismos que permitam ao agente ter conhecimento parcial ou total do cenário
   de atuação. No nı́vel mı́nimo, isso significa:

 7.1. possuir o tipo de dados scene , que permite armazenar a descrição de um cenário;
 7.2. permitir o carregamento ( load ) da descrição de um cenário, usando a linguagem secundária CiberRatoScene,
      cujo parsing é feito em tempo de execução;
 7.3. dotar a instrução print de capacidade de imprimir uma expressão do tipo scene .


## Nı́vel desejável

Enumeram-se a seguir as caracterı́sticas que uma descrição Mus2 de nı́vel desejável pode incorporar, para
além daquelas definidas para o nı́vel mı́nimo. Os ficheiros des-*.mus representam descrições Mus2 do
nı́vel desejável. Os ficheiros des-*.crs representam descrições CiberRatoScene do nı́vel desejável.
Possuem comentários que ajudam a compreender o significado das construções gramaticais usadas.

1. Deve expandir a implementação do conceito de comportamento de nı́vel mı́nimo, nomeadamente:

 1.1. permitir que as entradas possam ter valores por defeito;
 1.2. permitir que as entradas do comportamento interno ( connect ) tenham valores por defeito.

2. Deve expandir o suporte à instanciação de variáveis ( var ), de constantes ( const ) e de literais de nı́vel
   mı́nimo aos tipos:

 2.1. boolean – valor booleano, com os literais true e false ;
 2.2. point – contendo um par de números reais, acedidos individualmente pelos campos x e y , e usado
      para representar pontos e vetores;
 2.3. pose – contendo um triplo de números reais, representando uma pose, acedidos parcialmente pelos
      campos x e y , ambos do tipo real e h (de heading), do tipo angle , podendo ainda ser acedido
      pelo campo position (correspondendo ao par x , y ), do tipo point ;
 2.4. list of .. – listas de qualquer tipo, incluindo listas.

3. Deve expandir o suporte de expressões de nı́vel mı́nimo, nomeadamente:

 3.1. expressões booleanas, aplicável ao tipo boolean , incluindo os operadores relacionais e os operadores
      lógicos, com as precedências habituais.1
 3.2. aceitar a construção gramatical alias , que permite atribuir um pseudónimo a uma expressão; (note
      que não se trata de uma variável, uma vez que se a expressão contiver variáveis ou sensores, o valor
      da expressão pode mudar entre utilizações;)
 3.3. aceitar o operador . para acesso aos campos de expressões compostos, como é o caso do point , e
      com a precedência habitual;
   1 Siga a precedência do c++ (https://en.cppreference.com/w/cpp/language/operator_precedence).




                                                         3
 3.4. aceitar expressões aritméticas envolvendo o tipo de dados point ;
 3.5. aceitar o operador binário <-> , representando um número real correspondente à distância euclidiana
      entre dois pontos.
 3.6. aceitar o operador unário prefixo atan , aplicável a uma grandeza do tipo point e representando um
      ângulo correspondente ao ângulo do ponto relativamente ao semieixo positivo dos X (vulgo, arco
      tangente);
 3.7. aceitar o operador binário + aplicável a strings.
4. Deve expandir o suporte da instrução print de modo a:

 4.1. ser aplicável a expressões dos tipos point e pose ;
 4.2. ser aplicável a expressões do tipo list of ;
 4.3. aceitar listas de expressões.
5. Deve conter instruções de controlo de fluxo, nomeadamente:
 5.1. a instrução repetitiva while .. end ;
 5.2. a instrução condicional if .. end ;
 5.3. a instrução repetitiva for each .. in , que permite iterar sobre os elementos de uma lista.
6. Deve expandir a aplicação do operador sense , de modo a;
 6.1. incluir os sensores de área-alvo ( target ), que devolvem um valor booleano, o sensor de chão ( floor ),
      que devolve um número inteiro, o sensor de GPS ( GPS ), que devolve um ponto, os sensores de
      obstáculos ( infrared ), que devolvem um número real, e o sensor de colisões ( bumper ), que devolve
      um valor booleano;
 6.2. incluir os sensores de leds, para se saber o seu estado.
7. Considerando que o suporte a listas foi implementado, deve expandir os mecanismos de manipulação
   de cenários, nomeadamente:
 7.1. permitindo a iteração sobre a lista de paredes, a lista de faróis, a lista de área-alvo e a lista de
      pontos de partida, que uma instância do tipo scene pode conter;
 7.2. permitindo iterar sobre a lista de cantos (corners) que cada parede tem.
