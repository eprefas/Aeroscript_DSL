grammar AeroScript;

@header {
package no.uio.aeroscript.antlr;
}

WS           : [ \t\r\n\u000C]+ -> channel(HIDDEN);
COMMENT      : '/*' .*? '*/' -> channel(HIDDEN) ;
LINE_COMMENT : '//' ~[\r\n]* -> channel(HIDDEN) ;

LCURL   : '{';
RCURL   : '}';
LSQUARE : '[';
RSQUARE : ']';
LPAREN  : '(';
RPAREN  : ')';
ARROW   : '->';

NEG     : '--';
SEMI    : ';';
COMMA   : ',';

PLUS    : '+';
MINUS   : '-';
TIMES   : '*';

RETURN  : 'return';
TO      : 'to';
BASE    : 'base';
MOVE    : 'move';
BY      : 'by';
TURN    : 'turn';
LEFT    : 'left';
RIGHT   : 'right';
ASCEND  : 'ascend';
DESCEND : 'descend';
GROUND  : 'ground';
FOR     : 'for';
SECONDS : 'seconds';
AT      : 'at';
SPEED   : 'speed';

RANDOM  : 'random';
POINT   : 'point';

ON       : 'on';
OBSTACLE : 'obstacle';
LOW      : 'low';
BATTERY  : 'battery';
MESSAGE  : 'message';

ID: [a-zA-Z_]+;
NUMBER: [0-9]+('.'[0-9]+)?;

program : modedef+ ;

modedef : startArrow=ARROW? name=ID LCURL statement* RCURL (ARROW target=ID)? ;

statement : action (FOR duration=expression SECONDS | AT SPEED speed=expression)?  #ActionStatement
          | reaction                                                                #ReactionStatement
          ;

reaction : ON event ARROW target=ID ;

event : OBSTACLE                              #ObstacleEvent
      | LOW BATTERY                           #LowBatteryEvent
      | MESSAGE LSQUARE messageName=ID RSQUARE #MessageEvent
      ;

action : acDock     #DockAction
       | acMove     #MoveAction
       | acTurn     #TurnAction
       | acAscend   #AscendAction
       | acDescend  #DescendAction
       ;

acDock : RETURN TO BASE ;
acMove : MOVE (TO POINT point | BY distance=NUMBER) ;
acTurn : TURN (LEFT | RIGHT)? BY angle=expression ;
acAscend : ASCEND BY distance=expression ;
acDescend : DESCEND BY distance=expression | DESCEND TO GROUND ;

expression : NEG expression                    #NegExp
            | expression TIMES expression      #TimesExp
            | expression PLUS expression       #PlusExp
            | expression MINUS expression      #MinusExp
            | NUMBER                           #NumExp
            | RANDOM range?                    #RandomExp
            | POINT point                      #PointExp
            | LPAREN expression RPAREN         #ParentExp
            ;

point : LPAREN expression COMMA expression RPAREN ;
range : LSQUARE expression COMMA expression RSQUARE ;