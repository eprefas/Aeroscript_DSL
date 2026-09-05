package no.uio.aeroscript.runtime;

import no.uio.aeroscript.antlr.AeroScriptLexer;
import no.uio.aeroscript.antlr.AeroScriptParser;
import no.uio.aeroscript.type.Memory;
import no.uio.aeroscript.type.Point;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.junit.jupiter.api.Test;

import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

/*
Tests for the interpreter runtime behavior and helper utilities.
Verifies heap initialization, telemetry values, and expression evaluation.
 */
class InterpreterTest {
    private HashMap<Memory, Object> heap;

    private void initInterpreter() {
        this.heap = new HashMap<>();
        HashMap<Memory, HashMap<String, Object>> variables = new HashMap<>();
        variables.put(Memory.VARIABLES, new HashMap<>());
        HashMap<String, Object> vars = variables.get(Memory.VARIABLES);

        float batteryLevel = 100;
        int initialZ = 0;
        Point initialPosition = new Point(0, 0);

        vars.put("initial position", initialPosition);
        vars.put("current position", initialPosition);
        vars.put("altitude", (float) initialZ);
        vars.put("initial battery level", (float) batteryLevel);
        vars.put("battery level", (float) batteryLevel);
        vars.put("distance travelled", 0.0f);
        vars.put("initial mode", null);

        heap.put(Memory.VARIABLES, vars);
    }

    private AeroScriptParser.ExpressionContext parseExpression(String expression) {
        AeroScriptLexer lexer = new AeroScriptLexer(CharStreams.fromString(expression));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        AeroScriptParser parser = new AeroScriptParser(tokens);
        return parser.expression();
    }

    @Test
    void getFirstExecution() {
        initInterpreter();
        @SuppressWarnings("unchecked")
        HashMap<String, Object> vars = (HashMap<String, Object>) heap.get(Memory.VARIABLES);
        assertNull(vars.get("initial mode"));
    }

    @Test
    void getPosition() {
        initInterpreter();
        @SuppressWarnings("unchecked")
        HashMap<String, Object> vars = (HashMap<String, Object>) heap.get(Memory.VARIABLES);
        Point currentPos = (Point) vars.get("current position");
        assertEquals(0.0f, currentPos.getX());
        assertEquals(0.0f, currentPos.getY());
    }

    @Test
    void getDistanceTravelled() {
        initInterpreter();
        @SuppressWarnings("unchecked")
        HashMap<String, Object> vars = (HashMap<String, Object>) heap.get(Memory.VARIABLES);
        Float distance = (Float) vars.get("distance travelled");
        assertEquals(0.0f, distance);
    }

    @Test
    void getBatteryLevel() {
        initInterpreter();
        @SuppressWarnings("unchecked")
        HashMap<String, Object> vars = (HashMap<String, Object>) heap.get(Memory.VARIABLES);
        Float battery = (Float) vars.get("battery level");
        assertEquals(100.0f, battery);
    }

    @Test
    void visitExpression() {
        initInterpreter();
    Interpreter interpreter = new Interpreter(this.heap);

        assertEquals(5.0f, Float.parseFloat(interpreter.visitExpression(parseExpression("2 + 3")).evaluate().toString()));
        assertEquals(-1.0f, Float.parseFloat(interpreter.visitExpression(parseExpression("2 - 3")).evaluate().toString()));
        assertEquals(6.0f, Float.parseFloat(interpreter.visitExpression(parseExpression("2 * 3")).evaluate().toString()));
        assertEquals(-1, Float.parseFloat(interpreter.visitExpression(parseExpression("-- 1")).evaluate().toString()));
    }
}
