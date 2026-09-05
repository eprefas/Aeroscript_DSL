package no.uio.aeroscript.ast.stmt;

import no.uio.aeroscript.ast.expr.Expression;
import no.uio.aeroscript.type.Point;

/*
Action that makes the vehicle dock at a station or landing site.
Commonly used for shutdown or recharging.
 */
public class DockAction extends Statement {
    
    public DockAction() {
        super();
    }

    public DockAction(Expression duration, Expression speed) {
        this.duration = duration;
        this.speed = speed;
    }

    @Override
    public void execute() {
        System.out.println("Executing: return to base");
        
        Point currentPos = getCurrentPosition();
        float currentAltitude = getAltitude();
        
        float batteryConsumption = calculateBatteryConsumption(currentAltitude);
        float distanceToBase = calculateDistance(currentPos.getX(), currentPos.getY());
        
        validateSufficientBattery(batteryConsumption, "dock");
        setCurrentPosition(new Point(0.0f, 0.0f));
        consumeBattery(batteryConsumption);
        addDistance(distanceToBase);
        
        Float totalDistance = (Float) getVariables().get("distance travelled");
        System.out.printf("  Distance travelled: %.2f units%n", totalDistance);
        printTelemetry();
        checkBatteryDepletion();
    }
    
    private float calculateBatteryConsumption(float currentAltitude) {
        float batteryConsumption = currentAltitude;
        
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
    
    private float calculateDistance(float X, float Y) {
        return (float) Math.sqrt(X * X + Y * Y);
    }

}