package no.uio.aeroscript.runtime;

import no.uio.aeroscript.antlr.AeroScriptBaseVisitor;
import no.uio.aeroscript.antlr.AeroScriptParser.ActionStatementContext;
import no.uio.aeroscript.antlr.AeroScriptParser.AscendActionContext;
import no.uio.aeroscript.antlr.AeroScriptParser.DescendActionContext;
import no.uio.aeroscript.antlr.AeroScriptParser.DockActionContext;
import no.uio.aeroscript.antlr.AeroScriptParser.ExpressionContext;
import no.uio.aeroscript.antlr.AeroScriptParser.LowBatteryEventContext;
import no.uio.aeroscript.antlr.AeroScriptParser.MessageEventContext;
import no.uio.aeroscript.antlr.AeroScriptParser.MinusExpContext;
import no.uio.aeroscript.antlr.AeroScriptParser.ObstacleEventContext;
import no.uio.aeroscript.antlr.AeroScriptParser.ModedefContext;
import no.uio.aeroscript.antlr.AeroScriptParser.MoveActionContext;
import no.uio.aeroscript.antlr.AeroScriptParser.NegExpContext;
import no.uio.aeroscript.antlr.AeroScriptParser.NumExpContext;
import no.uio.aeroscript.antlr.AeroScriptParser.PlusExpContext;
import no.uio.aeroscript.antlr.AeroScriptParser.PointExpContext;
import no.uio.aeroscript.antlr.AeroScriptParser.ProgramContext;
import no.uio.aeroscript.antlr.AeroScriptParser.RandomExpContext;
import no.uio.aeroscript.antlr.AeroScriptParser.ReactionStatementContext;
import no.uio.aeroscript.antlr.AeroScriptParser.StatementContext;
import no.uio.aeroscript.antlr.AeroScriptParser.TimesExpContext;
import no.uio.aeroscript.antlr.AeroScriptParser.TurnActionContext;
import no.uio.aeroscript.ast.expr.*;
import no.uio.aeroscript.ast.stmt.*;
import no.uio.aeroscript.type.*;
import java.util.*;
/*
Interpreter for AeroScript programs.
Visits the AST to build internal mode tables, register events, and execute actions.
 */
public class Interpreter extends AeroScriptBaseVisitor<Object> {
    private HashMap<Memory, Object> heap;
    private HashMap<String, List<Statement>> modeTable = new HashMap<>();
    private Map<String, Runnable> messageListeners = new HashMap<>();
    private HashSet<String> startModes = new HashSet<>(); 
    private HashMap<String, String> modeTargets = new HashMap<>();
    private Map<String, String> messageToModeMap = new HashMap<>();
    private Map<String, String> lowBatteryEvents = new HashMap<>();
    private Map<String, String> obstacleEvents = new HashMap<>();
    
    private boolean lowBatteryTriggered;
    private boolean obstacleTriggered = false;
    private boolean eventTriggered = false;
    private String triggeredTargetMode = null;
    private String currentMode = null;
    private String modeBeingDefined;

    public Interpreter(HashMap<Memory, Object> heap) {
        this.heap = heap;
    }

    public Map<String, Runnable> getListeners() {
        return messageListeners;
    }

    @SuppressWarnings("unchecked")
    private Map<String, Object> variables() {
        return (Map<String, Object>) heap.get(Memory.VARIABLES);
    }



    // __________________ Program execution __________________
    
    public void executeProgram() {
        String startModeName = findStartMode();
        if (startModeName == null) {
            throw new IllegalStateException("No start mode found");
        }
        executeMode(startModeName);
    }
    
    private String findStartMode() {
        if (startModes.isEmpty()) {
            return null;
        }
        return startModes.iterator().next();
    }    
    
    
    public void executeMode(String modeName) {
        List<Statement> statements = modeTable.get(modeName);
        if (statements == null) {
            throw new RuntimeException("Mode not found: " + modeName);
        }

        System.out.println("Executing mode: " + modeName);

        eventTriggered = false;
        triggeredTargetMode = null;
        String previousMode = currentMode;
        currentMode = modeName;

        try {
            for (Statement statement : statements) {
                executeStatement(statement);
                checkBatteryLevel();
                
                if (eventTriggered && triggeredTargetMode != null) {
                    System.out.println("Event triggered! Transitioning to mode: " + triggeredTargetMode);
                    executeMode(triggeredTargetMode);
                    return;
                }
            }

            Map<String, Object> vars = variables();
            float batteryLevel = (Float) vars.get("battery level");
            String targetMode = modeTargets.get(modeName);
            if (targetMode != null && batteryLevel > 0 && !eventTriggered) {
                executeMode(targetMode);
            }
        } finally {
            currentMode = previousMode;
        }
    }
    

    private void executeStatement(Statement statement) {
        statement.setHeap(heap);
        statement.execute();
    }



    // __________________ Helper methods __________________

    private void checkBatteryLevel() {
    Map<String, Object> vars = variables();
        float batteryLevel = (Float) vars.get("battery level");
        
        if (batteryLevel < 20.0f && !lowBatteryTriggered) {
            lowBatteryTriggered = true;
            
            String targetMode = null;
            if (currentMode != null) {
                targetMode = lowBatteryEvents.get(currentMode);
            }
            if (targetMode == null && !lowBatteryEvents.isEmpty()) {
                targetMode = lowBatteryEvents.values().iterator().next();
            }
            
            if (targetMode != null) {
                System.out.println("Low battery detected! Triggering emergency mode: " + targetMode);
                eventTriggered = true;
                triggeredTargetMode = targetMode;
            }
        }
        
        if (batteryLevel <= 0) {
            System.out.println("Battery depleted! Drone has crashed!");
            throw new RuntimeException("Battery depleted, mission aborted");
        }
    }
    
    public void triggerMessage(String messageName) {
        String targetMode = messageToModeMap.get(messageName);
        if (targetMode != null) {
            System.out.println("Message '" + messageName + "' received! Executing mode: " + targetMode);
            executeMode(targetMode);
        } else {
            System.out.println("No reaction registered for message: " + messageName);
        }
    }
    
    public void triggerObstacle() {
        if (obstacleTriggered) {
            System.out.println("Obstacle already triggered in this execution.");
            return;
        }
        
        obstacleTriggered = true;
        String targetMode = null;
        if (currentMode != null) {
            targetMode = obstacleEvents.get(currentMode);
        }
        if (targetMode == null && !obstacleEvents.isEmpty()) {
            targetMode = obstacleEvents.values().iterator().next();
        }
        
        if (targetMode != null) {
            System.out.println("Obstacle detected! Transitioning to mode: " + targetMode);
            executeMode(targetMode);
        } else {
            System.out.println("No obstacle handler defined.");
        }
    }



    // __________________ Program visitor methods __________________
    
    @Override
    public Void visitProgram(ProgramContext ctx) {
        for (ModedefContext m : ctx.modedef()) {
            visitModedef(m);
        }
        return null;
    }

    @Override
    public Void visitModedef(ModedefContext ctx) {
        String name = ctx.name.getText();
        
        List<Statement> statements = new ArrayList<>();
        modeBeingDefined = name;
        for (StatementContext s : ctx.statement()) {
            Statement statement = (Statement) visit(s);
            if (statement != null) {
                statements.add(statement);
            }
        }
        modeBeingDefined = null;
        
        modeTable.put(name, statements);
        
        if (ctx.startArrow != null) {
            startModes.add(name);
        }
        
        if (ctx.target != null) {
            modeTargets.put(name, ctx.target.getText());
        }
        
        return null;
    }

    @Override
    public Statement visitActionStatement(ActionStatementContext ctx) {
        Statement statement = (Statement) visit(ctx.action());
        
        if (ctx.FOR() != null) {
            Expression duration = (Expression) visit(ctx.duration);
            statement.setDuration(duration);
        }
        if (ctx.AT() != null && ctx.SPEED() != null) {
            Expression speed = (Expression) visit(ctx.speed);
            statement.setSpeed(speed);
        }
        
        return statement;
    }

    @Override
    public Statement visitReactionStatement(ReactionStatementContext ctx) {
        String targetMode = ctx.reaction().target.getText();
        if (ctx.reaction().event() instanceof MessageEventContext) {
            MessageEventContext msgCtx = (MessageEventContext) ctx.reaction().event();
            String messageName = msgCtx.messageName.getText();
            messageToModeMap.put(messageName, targetMode);
            
            messageListeners.put(messageName, () -> {
                System.out.println("Message received: " + messageName);
                eventTriggered = true;
                triggeredTargetMode = targetMode;
            });
        } else if (ctx.reaction().event() instanceof LowBatteryEventContext) {
            if (modeBeingDefined != null) {
                lowBatteryEvents.put(modeBeingDefined, targetMode);
            }
        } else if (ctx.reaction().event() instanceof ObstacleEventContext) {
            if (modeBeingDefined != null) {
                obstacleEvents.put(modeBeingDefined, targetMode);
            }
        }
        return null;
    }




    // __________________ Helper method for tests __________________
    
    public Expression visitExpression(ExpressionContext ctx) {
        Expression expr = (Expression) visit(ctx);
        return expr;
    }

    // __________________ Expression visitors (needed for functionality) __________________

    @Override
    public Expression visitPlusExp(PlusExpContext ctx) {
        Expression left = (Expression) visit(ctx.expression(0));
        Expression right = (Expression) visit(ctx.expression(1));
        Expression result = new OperationExpression("SUM", left, right);
        return result;
    }

    @Override
    public Expression visitMinusExp(MinusExpContext ctx) {
        Expression left = (Expression) visit(ctx.expression(0));
        Expression right = (Expression) visit(ctx.expression(1));
        Expression result = new OperationExpression("SUB", left, right);
        return result;
    }

    @Override
    public Expression visitTimesExp(TimesExpContext ctx) {
        Expression left = (Expression) visit(ctx.expression(0));
        Expression right = (Expression) visit(ctx.expression(1));
        Expression result = new OperationExpression("MUL", left, right);
        return result;
    }

    @Override
    public Expression visitNumExp(NumExpContext ctx) {
        return new NumberExpression(Float.parseFloat(ctx.NUMBER().getText()));
    }

    @Override
    public Expression visitNegExp(NegExpContext ctx) {
        Expression expr = new NegNumberExpression((Expression) visit(ctx.expression()));
        return expr;
    }

    @Override
    public Expression visitPointExp(PointExpContext ctx) {
        Expression left = (Expression) visit(ctx.point().expression(0));
        Expression right = (Expression) visit(ctx.point().expression(1));
        Expression result = new PointExpression(left, right);
        return result;
    }

    @Override
    public Expression visitRandomExp(RandomExpContext ctx) {
        if (ctx.range() != null) {
            Expression left = (Expression) visit(ctx.range().expression(0));
            Expression right = (Expression) visit(ctx.range().expression(1));
            Expression result = new RangeExpression(left, right);
            return result;
        } 
        else {
            return new RangeExpression(new NumberExpression(0f), new NumberExpression(1f));
        }
    }

    // __________________ Action visitors __________________

    @Override
    public DockAction visitDockAction(DockActionContext ctx) {
        return new DockAction();
    }
 
    @Override
    public MoveAction visitMoveAction(MoveActionContext ctx) {
        if (ctx.acMove().point() != null) {
            Expression xExpression = (Expression) visit(ctx.acMove().point().expression(0));
            Expression yExpression = (Expression) visit(ctx.acMove().point().expression(1));
            return new MoveAction(xExpression, yExpression);
        } 
        else {
            Float distanceValue = Float.parseFloat(ctx.acMove().NUMBER().getText());
            NumberExpression distance = new NumberExpression(distanceValue);
            return new MoveAction(distance);
        }
    }

    @Override
    public TurnAction visitTurnAction(TurnActionContext ctx) {
        String direction = null;
        if (ctx.acTurn().LEFT() != null) {
            direction = "left";
        } 
        else if (ctx.acTurn().RIGHT() != null) {
            direction = "right";
        }
        Expression angle = (Expression) visit(ctx.acTurn().expression());
        return new TurnAction(direction, angle);
    }

    @Override
    public AscendAction visitAscendAction(AscendActionContext ctx) {
        Expression distance = (Expression) visit(ctx.acAscend().expression());
        return new AscendAction(distance);
    }

    @Override
    public DescendAction visitDescendAction(DescendActionContext ctx) {
        if (ctx.acDescend().GROUND() != null) {
            return new DescendAction();
        } else {
            Expression distance = (Expression) visit(ctx.acDescend().expression());
            return new DescendAction(distance);
        }
    }
}