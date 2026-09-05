package no.uio.aeroscript.ast.stmt;

import no.uio.aeroscript.ast.expr.Expression;

/*
Action that rotates the vehicle by a given angle or to a specified heading.
Does not directly change position but affects orientation for subsequent moves.
 */
public class TurnAction extends Statement {
    private final String direction;
    private final Expression angle;

    public TurnAction(String direction, Expression angle) {
        super();
        this.direction = direction;
        this.angle = angle;
    }

    public TurnAction(String direction, Expression angle, Expression duration, Expression speed) {
        this.duration = duration;
        this.speed = speed;
        this.direction = direction;
        this.angle = angle;
    }

    public String getDirection() {
        return direction;
    }

    public Expression getAngle() {
        return angle;
    }

    @Override
    public void execute() {
        String dir;
        if (direction != null) {
            dir = direction + " ";
        } 
        else {
            dir = "";
        }
        System.out.println("Executing: turn " + dir + "by " + angle.evaluate());
        
        float batteryConsumption = calculateBatteryConsumption();
        
        validateSufficientBattery(batteryConsumption, "turn");
        consumeBattery(batteryConsumption);
        
        printTelemetry();
        checkBatteryDepletion();
    }
    
    private float calculateBatteryConsumption() {
        float turn = Math.abs((Float) angle.evaluate());
        float batteryConsumption = turn * 0.3f;
        
        if (duration != null) {
            float time = (Float) duration.evaluate();
            batteryConsumption += time * 0.1f;
        }
        
        if (speed != null) {
            float speedVal = (Float) speed.evaluate();
            batteryConsumption += speedVal * 1.0f;
        }
        return batteryConsumption;
    }
    
    public float getAngleValue() {
        return (Float) angle.evaluate();
    }

}