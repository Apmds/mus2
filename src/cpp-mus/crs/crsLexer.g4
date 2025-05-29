lexer grammar crsLexer;

// keywords
// instances
BEACON : 'beacon';
SPOT : 'spot';
WALL : 'wall';
TARGET : 'target';
MODEL : 'model';

//important keywords
END : 'end';
VERTICAL : 'vertical';
HORIZONTAL : 'horizontal';
FLIP : 'flip';

// argumentsOfInstances
POSITION : 'position';
HEIGHT : 'height';
RADIUS : 'radius';
HEADING : 'heading';
DEGREES : 'degrees';
CORNERS : 'corners';

//keywords for data types
REAL : 'real';
INT : 'int';
POINT : 'point';

// user defined names
ID : [a-zA-Z_][a-zA-Z_0-9]*;

// operators
PLUS : '+';
MINUS : '-';
INCREMENT : '++';
DECREMENT : '--';

// other caracters
COLON : ':';
EQUALS : '=';
LP : '(';
RP : ')';
COMMA : ',';
SEMI_COLON : ';';
RIGHT_SQB : '[';
LEFT_SQB : ']';
DOT:'.';

// data types
INT_NUM : [0-9]+;
REAL_NUM : [0-9]+('.'[0-9]+)?;

//comments, whitespaces and other things to skip
LINE_COMMENT: '#' ~[\r\n]* -> skip;
NW: '\r'? '\n' -> skip;
WS: [ \t]+ -> skip;
ERROR: . ;

