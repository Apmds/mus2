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
	AGENT COLON body END
;

behaviorBlock: // behavior has params and then the body
	BEHAVIOR NAME COLON (inputDef SEMICOLON)* body END
;

// every body is the same
body:
	bodyContent+
;

// body content can be anythin
bodyContent:
    bodyLine SEMICOLON
    | whileCall
    | ifCall
    | foreachCall
;

bodyLine:
	   connectCall
	|  printCall
    |  waitCall
    |  ledCall
    |  varDec
    |  varAgn
    |  stopCall
    |  runCall
    |  aliasDef
    | moveCall
    ;

moveCall:
    moveContent ( ADD moveContent)*
    ;
moveContent:
        speedCall
    |  rotateCall
    | twistCall
    ;

twistCall:
    TWIST (LEFT | RIGHT) numExpr
    ;

// min1
connectCall:
	CONNECT withCall
	;

// declare variable
dec:
	(VAR | CONST) dataType NAME
	;

varDec: // variable declaration
     dec (EQUALS anyExpr) ?
    ;

varAgn: // variable assignment
    NAME ASSIGNOP anyExpr
    ;

anyExpr :
      numExpr                              #ExprNum
    | point                                #ExprPoint
    | memberAccess                         #ExprMember
    | NAME (LPR INTEGERV RPR)+             #ExprListElement
    | textExpr                             #ExprText
    | loadCall                             #ExprLoadScene
    |LPR  anyExpr (COMMA anyExpr)* RPR     #ExprList
    | cast                                 #ExprCast
    ;

waitCall:
    WAIT numExpr
    ;

ledCall:
      TURN led=(FINISH|VISITING|RETURNING) LED ON   #TurnLedOn
    | TURN led=(VISITING|RETURNING) LED OFF  #TurnLedOff
    ;

withCall:
	WITH (argument COMMA)* argument // CHANGE :
	;

rotateCall:
      ROTATE (LEFT|RIGHT)? AT numExpr
    ;

speedCall:
    SPEED AT numExpr
    ;

compassCall:
    COMPASS SENSE
    ;

// min2
stopCall:
    STOP
    ;

inputDef:
    INPUT dataType NAME
    ;

beaconCall:
    BEACON numExpr SENSE      #BeaconSense
  | BEACON COUNT              #BeaconCount
    ;

musValue:
        compassCall
    |   beaconCall
    |   targetCall
    |   floorCall
    |   gpsCall
    |   infraredCall
    |   bumperCall
    ;



// min3 calls

point:
        NAME                            #PointVar
    |   memberAccess                    #PointFromMemberAccess
    |   LP numExpr COMMA numExpr RP     #PointFromExpr
    |   POINTV                          #PointDirect
    |   gpsCall                         #PointGps
    ;

pointOperation:
    point op='<->' point  #PointDistance
    ;

cast:
    dataType LP anyExpr RP                              #NumExprCast
    ;

numExpr:
      LP numExpr RP                                     #NumExprParenthesis
    | NAME                                              #NumExprName
    | op1=numExpr op='and' op2=numExpr                  #LogicalAnd
    | op1=numExpr op='or' op2=numExpr                   #LogicalOr
    | pointOperation                                    #NumExprOpPoint
    | memberAccess                                      #NumFromMemberAccess
    | BOOLEANV                                          #NumExprBool
    | musValue                                          #NumFromMus
    | numExpr DEGREES                                   #NumExprToDegrees
    | REALV                                             #NumExprReal
    | INTEGERV                                          #NumExprInt
    | op=('++'|'--') numExpr                            #Prefix
    | op=('+'|'-') numExpr                              #UnarySign
    | numExpr (op='++'|'--')                            #Postfix
    | op1=numExpr op=('/'|'*'|'%') op2=numExpr          #MultDivMod
    | op1=numExpr op=('+'|'-') op2=numExpr              #AddSub
    | ATAN numExpr                                      #Atan
    | op1=numExpr op=('<<'|'>>') op2=numExpr            #BitShift
    | op1=numExpr op='&' op2=numExpr                    #BitAnd
    | op1=numExpr op='^' op2=numExpr                    #BitXor
    | op1=numExpr op='|' op2=numExpr                    #BitOr
    | op1=numExpr op=('<'|'>'|'<='|'>='|'<>'|'=') op2=numExpr   #Relational
    ;


memberAccess:
    | NAME '.' member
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
    | LISTOF dataType   #ListType
    ;

textExpr:
        readCall        #TextRead
    |   TEXT            #TextDirect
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
	NAME EQUALS anyExpr
    ;

printCall:
	PRINT (anyExpr) ((COMMA|ADD) (anyExpr))*
	;

aliasDef:
    ALIAS dataType NAME EQUALS numExpr
    ;

// ------------

whileCall:
    WHILE numExpr COLON body END
;

ifCall:
    IF numExpr COLON body (ELSE IF numExpr COLON body)* (ELSE body)? END
;


foreachCall:
    FOREACH NAME IN anyExpr COLON body END
;

targetCall: 
    TARGET INTEGERV SENSE      #TargetSense
  | TARGET COUNT                #TargetCount
    ;
floorCall: 
    FLOOR SENSE;
gpsCall: 
    GPS SENSE;
infraredCall: 
    INFRARED numExpr SENSE;
bumperCall: 
    BUMPER SENSE;



