- build -- este script deve chamar os comandos ANTLR4 necessários para compilar o vosso código, quer da linguagem principal, quer da secundária;
- compile -- este script deve aceitar como argumento o caminho absoluto ou relativo para um ficheiro exemplo (csh, iml ou mus, dependendo do tema), sobre ele aplicar o compilador gerado pelo script anterior e, caso não possua erros sintáticos nem semânticos, imprimir o nome (caminho) do ficheiro contendo o programa gerado;
- run -- este script deve aceitar como argumento o caminho absoluto ou relativo para o ficheiro gerado pelo script anterior, compilá-lo, caso se aplique, e executá-lo.

## Nota: 
Não esquecer de baixar o Runtime ANTLR4 para C++, ver ficheiro cpp-mus/crs/NOTAS.md
Os scripts devem ser rodados **na pasta src**, p.ex *bash build.sh*. A execução dos scripts em qualquer outra pasta que não a pasta src pode levar a erros indesejáveis.