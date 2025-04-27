parser grammar crsParser;

options {
    tokenVocab = crsLexer;
}

program : line* EOF;

line :
    (command)+ NW? // one or more commands separed by ";"
    | NW
;

command:
        (   expr |
            instance|
            assignment |
            declaration |
            declare_assign |
        )
         SEMI_COLON
    ;

expr:
        LP expr COMMA expr RP                 #ParenExpr
    |   op=(DECREMENT | INCREMENT) expr       #UnaryOpsExpr  // e.g., ++x or --x
    |   expr op=(PLUS | MINUS) expr           #AddSubExpr    // e.g., x + y or x - y
    |   sig=('+'|'-')? INT_NUM                #IntExpr
    |   sig=('+'|'-')? REAL_NUM               #RealExpr
    |   ID                                    #VariableExpr
    ;

cornerExpr:
       op=(INCREMENT|DECREMENT)? LP expr COMMA expr RP
       ;

cornerArgs:
    cornerExpr (MINUS cornerExpr)*
    ;



// instancies
argumentOfInstance : POSITION |HEIGHT | RADIUS | HEADING | DEGREES | CORNERS ;
instance :
        instanceBeacon
    |   instanceWall
    |   instanceSpot
    |   instanceTarget
    ;

// BEACON
argumentOfBeacon:
        POSITION EQUALS expr COMMA HEIGHT EQUALS expr
    |   HEIGHT EQUALS expr COMMA POSITION EQUALS expr
    ;

instanceBeacon:
    BEACON COLON argumentOfBeacon
    ;

// SPOT
argumentOfSpot:
        POSITION EQUALS expr COMMA HEADING EQUALS expr DEGREES
    |   HEADING EQUALS expr DEGREES COMMA POSITION EQUALS expr
    ;

instanceSpot:
    SPOT COLON argumentOfSpot
    ;

// TARGET
argumentOfTarget:
        POSITION EQUALS expr COMMA RADIUS EQUALS expr
    |   RADIUS EQUALS expr DEGREES COMMA POSITION EQUALS expr
    ;

instanceTarget:
    TARGET COLON argumentOfTarget
    ;


// WALL
argumentOfWall:
        HEIGHT EQUALS expr COMMA CORNERS EQUALS cornerArgs
    |   CORNERS EQUALS cornerArgs COMMA HEIGHT EQUALS expr
    ;

instanceWall:
    WALL COLON argumentOfWall
    ;


// assignemt
assignment :
    ID EQUALS expr (COMMA ID EQUALS expr)*
    ;

declaration:
        INT ID (COMMA ID)*  #IntDeclaration
    |   REAL ID (COMMA ID)* #RealDeclaration
    ;

declare_assign:
        REAL COLON ID EQUALS expr (COMMA ID EQUALS expr)* #RealDeclareAssign
    |   INT COLON ID EQUALS expr (COMMA ID EQUALS expr)*  #IntDeclareAssign
    ;
