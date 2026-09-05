package no.uio.aeroscript.ast.stmt;

import no.uio.aeroscript.ast.expr.Expression;
import no.uio.aeroscript.type.Memory;
import no.uio.aeroscript.type.Point;
import java.util.HashMap;

/*
Base class for all statement nodes in the AST (actions and expression statements).
Each subclass implements `execute` to perform runtime behavior.
 */
public abstract class Statement {
    protected Expression duration;
    protected Expression speed;
    protected HashMap<Memory, Object> heap;

    public void setHeap(HashMap<Memory, Object> heap) {
        this.heap = heap;
    }

    public void setDuration(Expression duration) {
        this.duration = duration;
    }

    public void setSpeed(Expression speed) {
        this.speed = speed;
    }

    @SuppressWarnings("unchecked")
    private HashMap<String, Object> vars() {
        return (HashMap<String, Object>) heap.get(Memory.VARIABLES);
    }

    public HashMap<String, Object> getVariables() {
        return vars();
    }

    public Point getCurrentPosition() {
        return (Point) vars().get("current position");
    }

    public void setCurrentPosition(Point position) {
        vars().put("current position", position);
    }

    public float getBatteryLevel() {
        return (Float) vars().get("battery level");
    }

    public void consumeBattery(float amount) {
        vars().put("battery level", Math.max(0, getBatteryLevel() - amount));
    }

    public float getAltitude() {
        return (Float) vars().get("altitude");
    }

    public void setAltitude(float altitude) {
        vars().put("altitude", Math.max(0, altitude));
    }

    public void addDistance(float distance) {
        Float current = (Float) vars().get("distance travelled");
        vars().put("distance travelled", current + distance);
    }

    protected void validateSufficientBattery(float required, String actionType) {
        if (getBatteryLevel() < required) {
            throw new RuntimeException(String.format(
                "Insufficient battery for %s action. Required: %.2f, Available: %.2f",
                actionType, required, getBatteryLevel()));
        }
    }

    protected void checkBatteryDepletion() {
        if (getBatteryLevel() <= 0) {
            Point pos = getCurrentPosition();
            Float distance = (Float) vars().get("distance travelled");
            throw new RuntimeException(String.format(
                "Battery depleted! Program terminated at position (%.2f, %.2f), altitude %.2f, after %.2f units travelled.",
                pos.getX(), pos.getY(), getAltitude(), distance));
        }
    }

    protected void printTelemetry() {
        Point pos = getCurrentPosition();
        System.out.printf("  Battery: %.1f%%%n", getBatteryLevel());
        System.out.printf("  Position: (%.2f, %.2f)%n", pos.getX(), pos.getY());
        System.out.printf("  Altitude: %.2f%n", getAltitude());
    }

    public abstract void execute();
}
