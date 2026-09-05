package no.uio.aeroscript.runtime;

import no.uio.aeroscript.ast.expr.NumberExpression;
import no.uio.aeroscript.ast.expr.RangeExpression;
import no.uio.aeroscript.ast.stmt.DescendAction;
import no.uio.aeroscript.ast.stmt.MoveAction;
import no.uio.aeroscript.type.Point;
import no.uio.aeroscript.type.Memory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

/*
Tests for action execution logic (move, descend, etc.).
Ensures actions update the heap and respect constraints like battery and ground.
 */
class ActionExecutorTest {

    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream outContent;
    private HashMap<Memory, Object> heap;

    @BeforeEach
    void setUpStreams() {
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        
        heap = new HashMap<>();
        HashMap<String, Object> vars = new HashMap<>();
        vars.put("initial position", new Point(0.0f, 0.0f));
        vars.put("current position", new Point(0.0f, 0.0f));
        vars.put("battery level", 100.0f);
        vars.put("initial battery level", 100.0f);
        vars.put("distance travelled", 0.0f);
        vars.put("altitude", 0.0f);
        heap.put(Memory.VARIABLES, vars);
    }

    @AfterEach
    void restoreStreams() {
        System.setOut(originalOut);
    }

    @Test
    void RandomEachExecution() {
        MoveAction move1 = new MoveAction(
            new RangeExpression(new NumberExpression(0f), new NumberExpression(100f)),
            new RangeExpression(new NumberExpression(0f), new NumberExpression(100f))
        );
        
        MoveAction move2 = new MoveAction(
            new RangeExpression(new NumberExpression(0f), new NumberExpression(100f)),
            new RangeExpression(new NumberExpression(0f), new NumberExpression(100f))
        );

        move1.setHeap(heap);
        move1.execute();
        Point firstPosition = move1.getCurrentPosition();

        HashMap<String, Object> vars = (HashMap<String, Object>) heap.get(Memory.VARIABLES);
        vars.put("current position", new Point(0.0f, 0.0f));
        vars.put("battery level", 100.0f);

        move2.setHeap(heap);
        move2.execute();
        Point secondPosition = move2.getCurrentPosition();

        boolean sameX = Math.abs(firstPosition.getX() - secondPosition.getX()) < 0.0001f;
        boolean sameY = Math.abs(firstPosition.getY() - secondPosition.getY()) < 0.0001f;
        assertFalse(sameX && sameY, "Random must reevaluate target coords");
    }

    @Test
    void DistanceForBattery() {
        HashMap<String, Object> vars = (HashMap<String, Object>) heap.get(Memory.VARIABLES);
        vars.put("altitude", 100.0f);
        
        DescendAction descendBy = new DescendAction(new NumberExpression(10f));
        descendBy.setHeap(heap);

        float initialBattery = (Float) vars.get("battery level");
        descendBy.execute();

        assertEquals(90f, (Float) vars.get("altitude"), 0.0001f);
        assertEquals(initialBattery - 6.0f, (Float) vars.get("battery level"), 0.0001f);
    }

    @Test
    void GroundIsBlocked() {
        HashMap<String, Object> vars = (HashMap<String, Object>) heap.get(Memory.VARIABLES);
        vars.put("altitude", 50.0f);
        
        DescendAction descendTooFar = new DescendAction(new NumberExpression(60f));
        descendTooFar.setHeap(heap);

        assertThrows(RuntimeException.class, () -> descendTooFar.execute());
    }
}
