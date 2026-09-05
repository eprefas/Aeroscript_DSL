package no.uio.aeroscript.ast.stmt;

import no.uio.aeroscript.ast.expr.Expression;

/*
Action that instructs the vehicle to ascend by a given amount.
Used in TakeOffLand mode and for direct commands.
 */
public class AscendAction extends Statement {
    private final Expression distance;

    public AscendAction(Expression distance) {
        super();
        this.distance = distance;
    }

    public AscendAction(Expression altitude, Expression duration, Expression speed) {
        this.duration = duration;
        this.speed = speed;
        this.distance = altitude;
    }

    public Expression getDistance() {
        return distance;
    }

    @Override
    public void execute() {
        System.out.println("Executing: ascend by " + distance.evaluate());
        
        float batteryConsumption = calculateBatteryConsumption();
        float altitudeChange = getAltitudeChange();
        
        validateSufficientBattery(batteryConsumption, "ascend");
        
        float newAltitude = getAltitude() + altitudeChange;
        setAltitude(newAltitude);
        consumeBattery(batteryConsumption);
        
        printTelemetry();
        checkBatteryDepletion();
    }
    
    private float calculateBatteryConsumption() {
        float ascend = (Float) distance.evaluate();
        float batteryConsumption = ascend * 0.6f;
    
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
    
    private float getAltitudeChange() {
        return (Float) distance.evaluate();
    }

}