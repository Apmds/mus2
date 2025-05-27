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

// every body is the same can be empty
body:
	bodyContent*
;

// body content can be anything
bodyContent:
      (bodyLine SEMICOLON)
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
    TWIST (LEFT | RIGHT) expr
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
     dec (EQUALS expr) ?
    ;

varAgn: // variable assignment
    NAME ASSIGNOP expr
    ;

waitCall:
    WAIT expr
    ;

ledCall:
      TURN led=(FINISH|VISITING|RETURNING) LED ON   #TurnLedOn
    | TURN led=(VISITING|RETURNING) LED OFF  #TurnLedOff
    ;

ledStateCall:
      led=(FINISH|VISITING|RETURNING) LED SENSE     #LedSense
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
    COMPASS SENSE
    ;

// min2
stopCall:
    STOP
    ;

inputDef:
    INPUT dataType NAME (EQUALS expr)?
    ;

beaconCall:
    BEACON expr SENSE      #BeaconSense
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
    |   ledStateCall
    ;

point:
        NAME                            #PointVar
    |   memberAccess                    #PointFromMemberAccess
    |   LP expr COMMA expr RP           #PointFromExpr
    |   POINTV                          #PointDirect
    |   gpsCall                         #PointGps
    ;

pose:
        NAME                            #PoseVar
    |   memberAccess                    #PoseFromMemberAccess
    |   LP expr COMMA expr COMMA expr RP #PoseFromExpr
    |   POSEV                           #PoseDirect
    ;

pointOperation:
    point op='<->' point  #PointDistance
    ;

cast:
    dataType LP expr RP                              #NumExprCast
    ;

expr
    : LP expr RP                                            #NumExprParenthesis
    | op=('++'|'--') expr                                   #Prefix
    | op=('+'|'-') expr                                     #UnarySign
    | expr (op='++'|'--')                                   #Postfix
    | ATAN expr                                             #Atan
    | expr DEGREES                                          #NumExprToDegrees
    | pointOperation                                        #NumExprOpPoint
    | memberAccess                                          #NumFromMemberAccess
    | musValue                                              #NumFromMus
    | NAME                                                  #NumExprName
    | BOOLEANV                                              #NumExprBool
    | REALV                                                 #NumExprReal
    | INTEGERV                                              #NumExprInt
    | op1=expr op=('/'|'*'|'%') op2=expr                    #MultDivMod
    | op1=expr op=('+'|'-') op2=expr                        #AddSub
    | textExpr op='+' textExpr                              #StringConcat
    | op1=expr op=('<<'|'>>') op2=expr                      #BitShift
    | op1=expr op='&' op2=expr                              #BitAnd
    | op1=expr op='^' op2=expr                              #BitXor
    | op1=expr op='|' op2=expr                              #BitOr
    | op1=expr op=('<'|'>'|'<='|'>='|'<>'|'=') op2=expr     #Relational
    | op1=expr op='and' op2=expr                            #LogicalAnd
    | op1=expr op='or' op2=expr                             #LogicalOr
    | point                                                 #ExprPoint
    | pose                                                  #ExprPose
    | memberAccess                                          #ExprMember
    | NAME (LPR expr RPR)                                   #ExprListElement
    | textExpr                                              #ExprText
    | loadCall                                              #ExprLoadScene
    | LPR  expr (COMMA expr)* RPR                           #ExprList
    | cast                                                  #ExprCast
    | sceneElement                                          #ExprSceneElement
    ;

memberAccess:
    NAME DOT member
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

sceneElement:
    NAME DOT member LPR expr RPR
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
	NAME EQUALS expr
    ;

printCall:
	PRINT (expr) ((COMMA) (expr))*
	;

aliasDef:
    ALIAS dataType NAME EQUALS expr
    ;

// ------------

whileCall:
    WHILE expr COLON body END
;

ifCall:
    IF expr COLON body (ELSE IF expr COLON body)* (ELSE body)? END
;

foreachCall:
    FOREACH NAME IN expr COLON body END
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
    INFRARED expr SENSE;
    
bumperCall: 
    BUMPER SENSE;

// Scene iteration support
sceneIteration:
    NAME DOT (WALLS | CORNERS | BEACONS | TARGETS | SPOTS)
    ;



