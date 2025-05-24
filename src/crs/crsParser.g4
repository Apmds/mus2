parser grammar crsParser;

options {
    tokenVocab = crsLexer;
}

program : line* EOF;

line :
    (command | model_declare)+ SEMI_COLON// one or more commands separed by ";"
    | NW
;

command:
        (
            instance|
            assignment |
            declaration |
            declare_assign |
            model_assign_values
        )
    ;

point:
    op=(INCREMENT|DECREMENT)? LP expr COMMA expr RP
;
expr:
    op=(DECREMENT | INCREMENT) expr           #UnaryOpsExpr
    |   expr op=(PLUS | MINUS) expr           #AddSubExpr
    |   sig=('+'|'-')? INT_NUM                #IntExpr
    |   sig=('+'|'-')? REAL_NUM               #RealExpr
    |   ID                                    #VariableExpr
    | ID DOT ID                               #OBJ_ATRIBUTE
    ;

pointExpr:
        point                                 #PointExprPoint
    |   ID                                    #PointExprId
    ;

cornerArgs:
    pointExpr (MINUS pointExpr)*
    ;

// instancies
instance :
        instanceBeacon
    |   instanceWall
    |   instanceSpot
    |   instanceTarget
    ;

// BEACON
argumentOfBeacon:
        POSITION EQUALS pointExpr COMMA HEIGHT EQUALS expr
    |   HEIGHT EQUALS expr COMMA POSITION EQUALS pointExpr
    ;

instanceBeacon:
    BEACON COLON argumentOfBeacon
    ;

// SPOT
argumentOfSpot:
        POSITION EQUALS pointExpr COMMA HEADING EQUALS expr DEGREES
    |   HEADING EQUALS expr DEGREES COMMA POSITION EQUALS pointExpr
    ;

instanceSpot:
    SPOT COLON argumentOfSpot
    ;

// TARGET
argumentOfTarget:
        POSITION EQUALS pointExpr COMMA RADIUS EQUALS expr
    |   RADIUS EQUALS expr DEGREES COMMA POSITION EQUALS pointExpr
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

//desejado a partir de agora
model_declare :
    MODEL ID RIGHT_SQB dataType=(INT | REAL | POINT) COLON ID (COMMA dataType=(INT | REAL | POINT) COLON ID)* LEFT_SQB COLON
    model_body END;

model_body :
   (instance SEMI_COLON)*;

model_modifier:
    (VERTICAL | HORIZONTAL) FLIP ( COMMA (VERTICAL | HORIZONTAL) FLIP )*;

val:
    expr |
    pointExpr
    ;

model_assign_values :
    ID COLON ID EQUALS val (ID EQUALS val)* (COMMA model_modifier)?;