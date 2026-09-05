package no.uio.aeroscript.type;

import no.uio.aeroscript.antlr.AeroScriptLexer;
import no.uio.aeroscript.antlr.AeroScriptParser;
import no.uio.aeroscript.runtime.Interpreter;
import no.uio.aeroscript.runtime.TypeCheck;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

/*
Unit tests for static type checking of AeroScript programs.
Verifies that invalid programs produce `TypeError` and valid ones pass.
 */
class TypeCheckingTest {
    
    private void parseFile(String filename) throws Exception {
        String path = "src/test/resources/type_tests/" + filename;
        String programSource = Files.readString(Paths.get(path));
        
        AeroScriptLexer lexer = new AeroScriptLexer(CharStreams.fromString(programSource));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        AeroScriptParser parser = new AeroScriptParser(tokens);
        AeroScriptParser.ProgramContext program = parser.program();
        
        TypeCheck typeCheck = new TypeCheck();
        typeCheck.check(program);
        
        HashMap<Memory, Object> heap = createTestHeap();
        Interpreter interpreter = new Interpreter(heap);
        interpreter.visit(program);
    }
    

    private HashMap<Memory, Object> createTestHeap() {
        HashMap<Memory, Object> heap = new HashMap<>();
        HashMap<String, Object> vars = new HashMap<>();
        
        vars.put("initial position", new Point(0, 0));
        vars.put("current position", new Point(0, 0));
        vars.put("altitude", 0.0f);
        vars.put("battery level", 100.0f);
        vars.put("initial battery level", 100.0f);
        vars.put("distance travelled", 0.0f);
        
        heap.put(Memory.VARIABLES, vars);
        return heap;
    }
    
    @Test
    void pointNestedCoordinateFails() {
        assertThrows(TypeError.class, () -> parseFile("point_coordinate_fail.aero"));
    }

    @Test
    void ascendPointFails() {
        assertThrows(TypeError.class, () -> parseFile("ascend_point_fail.aero"));
    }

    @Test
    void durationPointFails() {
        assertThrows(TypeError.class, () -> parseFile("duration_point_fail.aero"));
    }

    @Test
    void addNumPointFails() {
        assertThrows(TypeError.class, () -> parseFile("add_num_point_fail.aero"));
    }
}
