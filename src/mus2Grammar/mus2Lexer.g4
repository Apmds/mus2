lexer grammar mus2Lexer;

// KEYWORDS
XML: 'xml';
EXPORT: 'export';
LOAD: 'load' ;
READ: 'read' ;
OUTPUT: 'output';
AGENT: 'agent';
TO: 'to';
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
VISITING: 'visiting';
RETURNING: 'returning';
LED: 'led';
SPEED: 'speed';
STOP:'stop';
INPUT: 'input';
COMPASS: 'compass';
SENSE: 'sense';
BEACON: 'beacon';
COUNT: 'count';
TWIST: 'twist';
ALIAS: 'alias';
WHILE: 'while';
IF: 'if';
ELSE: 'else';
FOREACH: 'for each';
IN: 'in';
TARGET: 'target';
WALL: 'wall';
FLOOR: 'floor';
GPS: 'GPS';
INFRARED: 'infrared';
BUMPER: 'bumper';
DEGREES: 'degrees';

// AUX
fragment ESC: '\\'.;

LP :'(';
RP :')';
LPR: '[';
RPR: ']';

// LED
ON : 'on';
OFF : 'off';

// data types
ANGLE: 'angle';
REAL: 'real';
INTEGER: 'integer';
STRING: 'string';
SCENE: 'scene';
BOOLEAN: 'boolean';
POINT: 'point';
POSE: 'pose';
LISTOF: 'list of';

// Operators
ADD: '+';
SUB: '-';
MUL: '*';
DIV: '/';
EQUALS: '=';
ASSIGNOP : ':=' ;
PLUSPLUS: '++';
MINUSMINUS: '--';
MOD: '%';
DOT: '.';
// Point specific operators
DISTANCE: '<->';
ATAN: 'atan';
// Bitwise operators
SHIFTLEFT: '<<';
SHIFTRIGHT: '>>';
BITWISEAND: '&';
BITWISEXOR: '^';
BITWISEOR: '|';
// Logical operators
LOGICALAND: 'and';
LOGICALOR: 'or';
BOOLEANDIFFERENT: '<>';
LESSTHAN: '<';
LESSOREQUALS: '<=';
MORETHAN: '>';
MOREOREQUALS: '>=';

// Member names
X: 'x';
Y: 'y';
H: 'h';
POSITION: 'position';
ID: 'id';
WALLS: 'walls';
CORNERS: 'corners';
BEACONS: 'beacons';
TARGETS: 'targets';
SPOTS: 'spots';
RADIUS: 'radius';
HEIGHT: 'height';


// data types - format
INTEGERV : [0-9]+ ;         // Faltam números negativos
REALV : [0-9]+ '.' [0-9]+ ;
TEXT: '"'(.|ESC)*?'"';
BOOLEANV: 'true' | 'false';
POINTV: LP REALV COMMA REALV RP;
POSEV: LP REALV COMMA REALV COMMA REALV RP;
NAME : [a-zA-Z_] [a-zA-Z_0-9]* ;


// OTHERS
LINE_COMMENT: '//' ~[\r\n]* -> skip;
BLOCK_COMMENT: '/*' .*? '*/' -> skip;
//NW: '\r'? '\n';
//WS: [ \t]+ -> skip; Decidiu adotar-se que com a existência de pontos e virgulas e blocos "begin" .. end, podia não haver newlines consideradas
//                                                  ... o que por si só previne ocasiões que encontrei - Miguel
WS : [ \t\r\n]+ -> skip ;
ERROR: .;
