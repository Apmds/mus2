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

## Nvel minimo [ ]
Os ficheiros `min-*.mus` representam descrições Mus2 do nível mínimo.  
Os ficheiros `min-*.crs` representam descrições CiberRatoScene do nível mínimo.  
Possuem comentários que ajudam a compreender o significado das construções gramaticais usadas.

### 1. Comportamento

1.1. Definição de comportamentos (`behavior .. end`), que podem ter entradas (`input`). - [ ]

1.2. Definição do comportamento principal (`agent .. end`), que não contém entradas. - [ ]

1.3. Implementação do comportamento interno (`connect`). - [ ]

1.4. Invocação de comportamentos (`run`), com atribuição de valores às entradas (`with`), se as houver. - [ ]

### 2. Tipos de dados

2.1. Suporte à instanciação de variáveis (`var`), de constantes (`const`) e de literais dos tipos: - [ ]

- `integer` – número inteiro - [ ]
- `real` – número real - [ ]
- `angle` – número real representando um ângulo, com gama dinâmica no intervalo ] −180, +180] - [ ]
- `string` – sequência de caracteres entre aspas - [ ]

### 3. Expressões

3.1. Expressões aritméticas, aplicáveis aos tipos `integer`, `real` e `angle`, com operadores e precedências habituais. - [ ]

3.2. Operadores de conversão entre os tipos `integer`, `real`, `angle` e `string` (ex: `real("10.1")`). - [ ]

3.3. Construção gramatical `read` para ler uma `string` do standard input. - [ ]

### 4. Escrita no standard output

4.1. Instrução `print`, aplicável a todos os tipos suportados. - [ ]

### 5. Ações do robô

5.1. Ações de locomoção: `speed`, `twist`, `rotate`, `stop`, com modificadores sufixos. - [ ]

5.2. Ação de manipulação de LEDs: `turn`. - [ ]

5.3. Ação nula: `wait`. - [ ]

### 6. Leitura de sensores

6.1. Operador sufixo `sense` aplicado a sensores de farol (`beacon`) e bússola (`compass`) – ambos do tipo ângulo. - [ ]

### 7. Conhecimento do cenário

7.1. Tipo de dados `scene`, que armazena a descrição de um cenário. - [ ]

7.2. Instrução `load` para carregar a descrição de um cenário usando CiberRatoScene (parse em tempo de execução). - [ ]

7.3. Instrução `print` com capacidade de imprimir expressões do tipo `scene`. - [ ]



## Nivel desejado [ ]

Enumeram-se a seguir as características que uma descrição Mus2 de nível mínimo pode incorporar.  
Os ficheiros `min-*.mus` representam descrições Mus2 do nível mínimo.  
Os ficheiros `min-*.crs` representam descrições CiberRatoScene do nível mínimo.  
Possuem comentários que ajudam a compreender o significado das construções gramaticais usadas.

### 1. Comportamento

1.1. Definição de comportamentos (`behavior .. end`), que podem ter entradas (`input`). - [ ]

1.2. Definição do comportamento principal (`agent .. end`), que não contém entradas. - [ ]

1.3. Implementação do comportamento interno (`connect`). - [ ]

1.4. Invocação de comportamentos (`run`), com atribuição de valores às entradas (`with`), se as houver. - [ ]

### 2. Tipos de dados

2.1. Suporte à instanciação de variáveis (`var`), de constantes (`const`) e de literais dos tipos: - [ ]

- `integer` – número inteiro - [ ]
- `real` – número real - [ ]
- `angle` – número real representando um ângulo, com gama dinâmica no intervalo ] −180, +180] - [ ]
- `string` – sequência de caracteres entre aspas - [ ]

### 3. Expressões

3.1. Expressões aritméticas, aplicáveis aos tipos `integer`, `real` e `angle`, com operadores e precedências habituais. - [ ]

3.2. Operadores de conversão entre os tipos `integer`, `real`, `angle` e `string` (ex: `real("10.1")`). - [ ]

3.3. Construção gramatical `read` para ler uma `string` do standard input. - [ ]

### 4. Escrita no standard output

4.1. Instrução `print`, aplicável a todos os tipos suportados. - [ ]

### 5. Ações do robô

5.1. Ações de locomoção: `speed`, `twist`, `rotate`, `stop`, com modificadores sufixos. - [ ]

5.2. Ação de manipulação de LEDs: `turn`. - [ ]

5.3. Ação nula: `wait`. - [ ]

### 6. Leitura de sensores

6.1. Operador sufixo `sense` aplicado a sensores de farol (`beacon`) e bússola (`compass`) – ambos do tipo ângulo. - [ ]

### 7. Conhecimento do cenário

7.1. Tipo de dados `scene`, que armazena a descrição de um cenário. - [ ]

7.2. Instrução `load` para carregar a descrição de um cenário usando CiberRatoScene (parse em tempo de execução). - [ ]

7.3. Instrução `print` com capacidade de imprimir expressões do tipo `scene`. - [ ]




## Nível avançado [ ]

Não há ficheiros exemplo para este nível.

### 1. Deve expandir a implementação do conceito de comportamento de nível desejável, nomeadamente:  
1.1. permitir que os comportamentos possam ter saídas (output) e definir e implementar uma abordagem para aceder aos valores das saídas após a invocação de um comportamento; [ ]  
1.2. introduzir os tipos de dados `behavior`, `sensor`, `led`, `action`. [ ]  

### 2. Deve expandir o suporte à instanciação de variáveis (`var`), de constantes (`const`) e de literais de nível desejável aos tipos:  
2.1. `velocity` – contendo um par de números reais, que podem ser vistos segundo duas perspetivas:  
- a velocidade tangencial individual de cada roda, acedidas individualmente pelas componentes `left` e `right`; [ ]  
- uma velocidade tangencial e uma velocidade angular, acedidas individualmente pelas componentes `tangential` e `angular`. [ ]  

### 3. Deve expandir o suporte de expressões de nível desejável, nomeadamente:  
3.1. aceitar expressões aritméticas envolvendo o tipo de dados `pose`; [ ]  
3.2. aceitar expressões aritméticas envolvendo o tipo de dados `velocity`; [ ]  
3.3. expandir o âmbito da construção `read` (por exemplo, para `read key`), de modo a permitir a leitura de teclas, sem necessidade de carregar no ENTER; [ ]  
3.4. permitir o acesso a opções dadas na linha de comando. [ ]  

### 4. Deve expandir o âmbito da instrução `print` de modo a:  
4.1. ser aplicável a expressões do tipo `velocity`; [ ]  
4.2. aceitar saída formatada. [ ]  

### 5. Deve expandir o suporte a ações, nomeadamente:  
5.1. aceitar a ação de locomoção `move` aplicável a uma expressão do tipo `velocity`. [ ]  

### 6. Deve expandir os mecanismos suportados para a manipulação de cenários, nomeadamente:  
6.1. permitir a construção de cenários; [ ]  
6.2. permitir a exportação de cenários em formatos predefinidos. [ ]  

### 7. ...  

## Extra [ ]
... escrever o que foi adicionado
