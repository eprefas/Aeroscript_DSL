package no.uio.aeroscript.ast.stmt;

import no.uio.aeroscript.ast.expr.Expression;
import no.uio.aeroscript.type.Point;

/*
Action to move the vehicle to a specified point in the coordinate system.
Checks battery level and updates position upon execution.
 */
public class MoveAction extends Statement {
    private final boolean isPoint;
    private final Expression xExpression;
    private final Expression yExpression;
    private final Expression distance;
    private Point lastTarget;

    public MoveAction(Expression xExpression, Expression yExpression) {
        super();
        this.isPoint = true;
        this.xExpression = xExpression;
        this.yExpression = yExpression;
        this.distance = null;
    }

    public MoveAction(Expression xExpression, Expression yExpression, Expression duration, Expression speed) {
        this.duration = duration;
        this.speed = speed;
        this.isPoint = true;
        this.xExpression = xExpression;
        this.yExpression = yExpression;
        this.distance = null;
    }

    public MoveAction(Expression distance) {
        super();
        this.isPoint = false;
        this.xExpression = null;
        this.yExpression = null;
        this.distance = distance;
    }

    public MoveAction(Expression distance, Expression duration, Expression speed) {
        this.duration = duration;
        this.speed = speed;
        this.isPoint = false;
        this.xExpression = null;
        this.yExpression = null;
        this.distance = distance;
    }

    public boolean isPoint() {
        return isPoint;
    }

    public Expression getDistance() {
        return distance;
    }

    public Point evaluateTargetPoint() {
        if (!isPoint) {
            return null;
        }
        float x = ((Number) xExpression.evaluate()).floatValue();
        float y = ((Number) yExpression.evaluate()).floatValue();
        Point point = new Point(x, y);
        this.lastTarget = point;
        return point;
    }

    //Endring + fjerne last greiene
    public Point getTargetPoint() {
        Point point = this.lastTarget;
        this.lastTarget = null;
    
        if (point != null) {
            return point;
        }
    
        return evaluateTargetPoint();
    }

    public float resolveDistanceValue() {
        if (distance == null) {
            return 0.0f;
        }
        return ((Number) distance.evaluate()).floatValue();
    }

    public float calculateDistance(float currentX, float currentY, Point targetPoint) {
        if (isPoint) {
            float dx = targetPoint.getX() - currentX;
            float dy = targetPoint.getY() - currentY;
            return (float) Math.sqrt(dx * dx + dy * dy);
        }
        return resolveDistanceValue();
    }

    public float[] calculateNewPosition(float currentX, float currentY, float moveDistance, Point targetPoint) {
        if (isPoint) {
            return new float[]{targetPoint.getX(), targetPoint.getY()};
        }
        return new float[]{currentX + moveDistance, currentY};
    }

    public float calculateBatteryConsumption(float moveDistance) {
        float multiplier;
        if (isPoint) {
            multiplier = 0.7f;
        } 
        else {
            multiplier = 0.5f;
        }
        float batteryConsumption = moveDistance * multiplier;

        if (duration != null) {
            float timeValue = ((Number) duration.evaluate()).floatValue();
            batteryConsumption += timeValue * 0.1f;
        }

        if (speed != null) {
            float speedValue = ((Number) speed.evaluate()).floatValue();
            batteryConsumption += speedValue;
        }

        return batteryConsumption;
    }

    @Override
    public void execute() {
        Point currentPos = getCurrentPosition();
        float currentX = currentPos.getX();
        float currentY = currentPos.getY();

        Point targetPoint = null;
        float moveDistance;

        if (isPoint) {
            targetPoint = getTargetPoint();
            moveDistance = calculateDistance(currentX, currentY, targetPoint);
            System.out.println("Executing: move to point (" + targetPoint.getX() + ", " + targetPoint.getY() + ")");
        } else {
            moveDistance = resolveDistanceValue();
            System.out.println("Executing: move by " + moveDistance);
        }

        float batteryConsumption = calculateBatteryConsumption(moveDistance);
        float[] newPos = calculateNewPosition(currentX, currentY, moveDistance, targetPoint);

        validateSufficientBattery(batteryConsumption, "move");
        setCurrentPosition(new Point(newPos[0], newPos[1]));
        consumeBattery(batteryConsumption);
        addDistance(moveDistance);
        
        printTelemetry();
        checkBatteryDepletion();
    }

}