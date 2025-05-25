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
	( bodyLine? SEMICOLON | whileCall | ifCall | foreachCall )*
;
behaviorBody:
	( bodyLine? SEMICOLON | whileCall | ifCall | foreachCall )*
    ;
bodyLine:
	   connectCall
	|  printCall
    |  speedCall
    |  waitCall
    |  rotateCall
    |  turnCall
    |  varDec
    |  varAgn
    |  stopCall
    |  runCall
    |  inputDef
    |  aliasDef
    ;

// min1
connectCall:
	CONNECT withCall
	;
varDec: // variable declaration
    (VAR | CONST) dataType NAME EQUALS expr
    |(VAR | CONST) dataType NAME
    ;
varAgn: // variable assignment
    NAME ASSIGNOP expr
    ;
waitCall:
    WAIT expr
    ;
turnCall:
      TURN FINISH LED ON   #TurnFinishLedOn
    | TURN FINISH LED OFF  #TurnFinishLedOff
    | TURN VISITING LED ON  #TurnVisitingLedOn
    | TURN VISITING LED OFF  #TurnVistingLedOff
    | TURN RETURNING LED ON  #TurnReturningLedOff
    | TURN RETURNING LED OFF  #TurnReturningLedOff
    ;
withCall:
	WITH (argument COMMA)* argument // CHANGE :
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
    INPUT dataType NAME (EQUALS expr)?
    ;
beaconCall:
    BEACON expr musVar      #BeaconSense
  | BEACON COUNT            #BeaconCount
    ;
musValue:
    compassCall
    | beaconCall
    | targetCall
    | floorCall
    | gpsCall
    | infraredCall
    | bumperCall
    | ledCall
    ;

// min3 calls

// aux
musVar:
    SENSE #MusVarSense
    ;
expr:
      LP expr RP                                    #ExprParenthesis
    | NAME '.' member                               #ExprNameMember
    | NAME                                          #ExprName
    | TWIST (LEFT | RIGHT) expr                     #ExprTwist
    | expr CORNERS                                  #ExprCornersAccess
    | valGet                                        #ExprValGet
    | expr (op='++'|'--')                           #ExprPostfix
    | dataType LP expr RP                           #ExprCast
    | op=('++'|'--') expr                           #ExprPrefix
    | op=('+'|'-') expr                             #ExprUnarySign
    | op1=expr op=('/'|'*'|'%') op2=expr            #ExprMultDivMod
    | op1=expr op=('+'|'-') op2=expr                #ExprAddSub
    | op1=expr op='<->' op2=expr                    #ExprDistance
    | ATAN expr                                     #ExprAtan
    | op1=expr op=('<<'|'>>') op2=expr              #ExprBitShift
    | op1=expr op=('<'|'>'|'<='|'>=') op2=expr      #ExprRelational
    | op1=expr op=('='|'<>') op2=expr               #ExprEquality
    | op1=expr op='&' op2=expr                      #ExprBitAnd
    | op1=expr op='^' op2=expr                      #ExprBitXor
    | op1=expr op='|' op2=expr                      #ExprBitOr
    | op1=expr op='and' op2=expr                  #ExprLogicalAnd
    | op1=expr op='or' op2=expr                   #ExprLogicalOr
    ;
member:
    X
  | Y
  | H
  | POSITION
  | ID
  | WALLS
  | CORNERS
  | BEACONS
  | TARGETS
  | SPOTS
    ;
dataType:
      ANGLE             #AngleType
    | REAL              #RealType
    | INTEGER           #IntegerType
    | STRING            #StringType
    | SCENE             #SceneType
    | BOOLEAN           #BooleanType
    | POINT             #PointType
    | POSE              #PoseType
    | LISTOF dataType   #ListType
    ;
valGet: 
      (REALV|INTEGERV) DEGREES                              #AngleDegreesValue
    | REALV                                                 #RealValue
    | INTEGERV                                              #IntegerValue
    | TEXT                                                  #TextValue
    | BOOLEANV                                              #BooleanValue
    | POINTV                                                #PointValue
    | POSEV                                                 #PoseValue
    | LPR (valGet (COMMA valGet)*)? RPR                     #ListValue              // Uma lista concretamente
    | NAME (LPR INTEGERV RPR)+                              #ListElementValue       // Valor contido numa lista
    | musValue                                              #MusGetValue
    | readCall                                              #ReadValue
    | loadCall                                              #LoadValue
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
	NAME EQUALS expr
    ;

printCall:
	PRINT (expr) (COMMA (expr))*
	;

aliasDef:
    ALIAS dataType NAME EQUALS expr
    ;

// ------------

whileCall:
    WHILE expr COLON whileBody END
;

whileBody:
	( bodyLine? SEMICOLON | whileCall | ifCall | foreachCall )*
;

ifCall:
    IF expr COLON ifBody (ELSE IF expr COLON ifBody)* (ELSE ifBody)? END
;

ifBody:
	( bodyLine? SEMICOLON | whileCall | ifCall | foreachCall )*
;

foreachCall:
    FOREACH NAME IN expr COLON foreachBody END
;

foreachBody:
	( bodyLine? SEMICOLON | whileCall | ifCall | foreachCall )*    
;



targetCall: 
    TARGET INTEGERV musVar      #TargetSense
  | TARGET COUNT                #TargetCount
    ;
floorCall: 
    FLOOR musVar;
gpsCall: 
    GPS musVar;
infraredCall: 
    INFRARED expr musVar;
bumperCall: 
    BUMPER musVar;
ledCall: 
    LED musVar;



