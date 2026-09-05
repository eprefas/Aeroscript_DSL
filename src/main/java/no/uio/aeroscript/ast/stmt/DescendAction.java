package no.uio.aeroscript.ast.stmt;

import no.uio.aeroscript.ast.expr.Expression;

/*
Action that instructs the vehicle to descend by a specified amount.
Used in modes that require controlled descent.
 */
public class DescendAction extends Statement {
    private final boolean isGround;
    private final Expression distance;
   
    public DescendAction() {
        super();
        this.isGround = true;
        this.distance = null;
    }
    
    public DescendAction(Expression distance) {
        super();
        this.isGround = false;
        this.distance = distance;
    }

    public DescendAction(Expression duration, Expression speed) {
        this.duration = duration;
        this.speed = speed;
        this.isGround = true;
        this.distance = null;
    }

    public DescendAction(Expression altitude, Expression duration, Expression speed) {
        this.duration = duration;
        this.speed = speed;
        this.isGround = false;
        this.distance = altitude;
    }

    public boolean isGround() {
        return isGround;
    }

    public Expression getDistance() {
        return distance;
    }

    @Override
    public void execute() {
        if (isGround) {
            System.out.println("Executing: descend to ground");
        } else {
            System.out.println("Executing: descend by " + ((Number) distance.evaluate()).floatValue());
        }
        
        float currentAltitude = getAltitude();
        float batteryConsumption = calculateBatteryConsumption(currentAltitude);
        float altitudeChange = getAltitudeChange(currentAltitude);
        
        validateSufficientBattery(batteryConsumption, "descend");
        validateDescend(altitudeChange);
        
        float newAltitude = currentAltitude + altitudeChange;
        setAltitude(newAltitude);
        consumeBattery(batteryConsumption);
        
        printTelemetry();
        checkBatteryDepletion();
    }
    
    private void validateDescend(float altitudeChange) {
        float newAltitude = getAltitude() + altitudeChange;
        if (newAltitude < 0) {
            throw new RuntimeException("Cannot descend below ground level");
        }
    }
    
    private float calculateBatteryConsumption(float currentAltitude) {
        float descent = getDescentAmount(currentAltitude);
        float batteryConsumption;
        if (isGround) {
            batteryConsumption = currentAltitude * 0.2f;
        } 
        else {
            batteryConsumption = descent * 0.6f;
        }
        
        if (duration != null) {
            float time = ((Number) duration.evaluate()).floatValue();
            batteryConsumption += time * 0.1f;
        }
        
        if (speed != null) {
            float speedVal = ((Number) speed.evaluate()).floatValue();
            batteryConsumption += speedVal * 1.0f;
        }
        
        return batteryConsumption;
    }

    private float getAltitudeChange(float currentAltitude) {
        float descent = getDescentAmount(currentAltitude);
        return -descent;
    }

    private float getDescentAmount(float currentAltitude) {
        if (isGround) {
            return currentAltitude;
        } 
        else {
            return ((Number) distance.evaluate()).floatValue();
        }
    }

}