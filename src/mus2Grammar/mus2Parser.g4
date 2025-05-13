parser grammar mus2Parser;

options {
    tokenVocab = mus2Lexer;
}

main: command* EOF;

command:
	commandType
	;
commandType:
	  agentBlock
    | behaviorBlock
	;

// code blocks
agentBlock:
	AGENT COLON agentBody END
;
behaviorBlock:
	BEHAVIOR NAME COLON behaviorBody END
;

// block body
agentBody:
	( bodyLine? SEMICOLON )*
;
behaviorBody:
    ( bodyLine? SEMICOLON )*
    ;
bodyLine:
	   connectCall
	|  printCall
    |  speedCall
    |  waitCall
    |  rotateCall
    |  turnCall
    |  twistCall
    |  varDec
    |  varAgn
    |  stopCall
    |  runCall
    |  inputDef
    ;

// min1
connectCall:
	CONNECT withCall
	;
varDec: // variable declaration
    (VAR | CONST) dataType NAME EQUALS (valGet | cast)
    |(VAR | CONST) dataType NAME
    ;
varAgn: // variable assignment
    NAME ASSIGNOP (valGet | cast)
    ;
waitCall:
    WAIT expr
    ;
turnCall:
    TURN FINISH LED ON #TurnFinishLedOn
    |TURN FINISH LED OFF #TurnFinishLedOff
    ;
withCall:
	WITH (argument COMMA)* argument // CHANGE :
	;
twistCall:
    TWIST (LEFT | RIGHT)
    ;
rotateCall:
      ROTATE (LEFT|RIGHT)? AT expr
    ;
speedCall:
    SPEED AT expr
    ;
compassCall:
    COMPASS musVar
    ;

// min2
stopCall:
    STOP
    ;
inputDef:
    INPUT dataType NAME
    ;
beaconCall:
    BEACON INTEGERV musVar
    ;
musValue:
    compassCall
    | beaconCall
    ;

// min3 calls

// aux
musVar:
    SENSE #MusVarSense
    ;
expr:
      NAME                              #ExprName
    | opType                            #ExprArgumentValue
    | op=('+'|'-') opType               #ExprArgumentValue
    | op1=expr op=('/'|'*') op2=expr    #ExprMultDiv
    | op1=expr op=('+'|'-') op2=expr    #ExprAddSub
    ;
dataType:
      ANGLE     #AngleType
    | REAL      #RealType
    | INTEGER   #IntegerType
    | STRING    #StringType
    | SCENE     #SceneType
    ;
argumentValue: opType | TEXT;
opType: REALV | INTEGERV;
valGet:
       musValue     #ValGetMusValue
    |  readCall     #ValGetRead
    |  loadCall     #ValGetLoad
    |  expr         #ValGetExpr
    |  TEXT         #ValGetText
    ;

valueCall:
	  loadCall
	| readCall
	;
loadCall:
	LOAD (TEXT|NAME)
	;
readCall:
	READ (TEXT|NAME)
	;
runCall:
	RUN NAME (withCall)?
;

argument:
	NAME EQUALS valGet
    ;

printCall:
	PRINT valGet (COMMA valGet)*
	;
cast:
    dataType LP valGet RP
    ;

