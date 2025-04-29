lexer grammar mus2Lexer;

// KEYWORDS
LOAD: 'load' ;
READ: 'read' ;
AGENT: 'agent';
END: 'end';
COLON: ':';
SEMICOLON: ';';
RUN: 'run';
CONNECT: 'connect';
WITH: 'with';
PRINT: 'print';
VAR: 'var';
CONST: 'const';
COMMA: ',';
BEHAVIOR: 'behavior';
WAIT: 'wait';
ROTATE: 'rotate';
LEFT: 'left';
RIGHT: 'right';
AT: 'at';
TURN: 'turn';
FINISH: 'finish';
LED: 'led';
SPEED: 'speed';
STOP:'stop';
INPUT: 'input';
COMPASS: 'compass';
SENSE: 'sense';
BEACON: 'beacon';
TWIST: 'twist';

// AUX
fragment ESC: '\\'.;

LP :'(';
RP :')';

// LED
ON : 'on';
OFF : 'off';

// data types
ANGLE: 'angle';
REAL: 'real';
INTEGER: 'integer';
STRING: 'string';
SCENE: 'scene';

// data types - format
INTEGERV : [0-9]+ ;
REALV : [0-9]+ '.' [0-9]+ ;
TEXT: '"'(.|ESC)*?'"';
NAME : [a-zA-Z_] [a-zA-Z_0-9]* ;

// Operators
ADD: '+';
SUB: '-';
MUL: '*';
DIV: '/';
EQUALS: '=';
ASSIGNOP : ':=' ;

// OTHERS
LINE_COMMENT: '//' ~[\r\n]* -> skip;
BLOCK_COMMENT: '/*' .*? '*/' -> skip;
//NW: '\r'? '\n';
//WS: [ \t]+ -> skip; Decidiu adotar-se que com a existência de pontos e virgulas e blocos "begin" .. end, podia não haver newlines consideradas
//                                                  ... o que por si só previne ocasiões que encontrei - Miguel
WS : [ \t\r\n]+ -> skip ;
ERROR: .;