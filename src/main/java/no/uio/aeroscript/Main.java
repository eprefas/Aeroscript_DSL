package no.uio.aeroscript;

import no.uio.aeroscript.antlr.AeroScriptLexer;
import no.uio.aeroscript.antlr.AeroScriptParser;

import no.uio.aeroscript.runtime.Interpreter;
import no.uio.aeroscript.runtime.TypeCheck;
import no.uio.aeroscript.type.Memory;
import no.uio.aeroscript.type.Point;
import no.uio.aeroscript.runtime.REPL;
import java.util.Scanner;
import java.util.NoSuchElementException;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.misc.ParseCancellationException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;

/*
Main entry point for the AeroScript application.
Loads a .aero file, runs type checking and interpretation, then starts an interactive REPL.
 */
public class Main {
    public static void main(String[] args) {
        System.setProperty("org.jline.terminal.dumb", "true");
        HashMap<Memory, Object> heap = new HashMap<>();
        float batteryLevel;
        Point initialPosition;

        if (args.length < 1) {
            System.err.println("Usage: java -jar aeroscript.jar <path to file> [-b <battery level>] [-p <x> <y>]");
            System.exit(1);
        }
        String path = args[0];
        if (args.length > 1 && args[1].equals("-b")) {
            batteryLevel = Float.parseFloat(args[2]);
        } else if (args.length > 3 && args[4].equals("-b")) {
            batteryLevel = Float.parseFloat(args[5]);
        } else {
            batteryLevel = 100.0f;
        }

        if (args.length > 1 && args[1].equals("-p")) {
            initialPosition = new Point(Float.parseFloat(args[2]), Float.parseFloat(args[3]));
        } else if (args.length > 3 && args[3].equals("-p")) {
            initialPosition = new Point(Float.parseFloat(args[4]), Float.parseFloat(args[5]));
        } else {
            initialPosition = new Point(0.0f, 0.0f);
        }

        HashMap<Memory, HashMap<String, Object>> variables = new HashMap<>();
        variables.put(Memory.VARIABLES, new HashMap<>());
        HashMap<String, Object> vars = variables.get(Memory.VARIABLES);

        vars.put("initial position", initialPosition);
        vars.put("current position", initialPosition);
        vars.put("battery level", batteryLevel);
        vars.put("initial battery level", batteryLevel);
        vars.put("distance travelled", 0.0f);
        vars.put("altitude", 0.0f);

        heap.put(Memory.VARIABLES, vars);
        
    Interpreter interpreter = new Interpreter(heap);
        
        try {
            String content = new String(Files.readAllBytes(Paths.get(path)));
            try {
                AeroScriptLexer lexer = new AeroScriptLexer(CharStreams.fromString(content));
                CommonTokenStream tokens = new CommonTokenStream(lexer);
                AeroScriptParser parser = new AeroScriptParser(tokens);
                AeroScriptParser.ProgramContext program = parser.program();

                TypeCheck typeCheck = new TypeCheck();
                typeCheck.check(program);

                interpreter.visit(program);
                
                interpreter.executeProgram();

                REPL repl = new REPL(heap, interpreter.getListeners(), interpreter);
                System.out.println("Welcome to the AeroScript REPL!");
                // REPL using Scanner (important in report)
                try (Scanner scanner = new Scanner(System.in)) {
                    while(!repl.isTerminating()) {
                        System.out.print("MO> ");
                        try {
                            String line = scanner.nextLine().trim();
                            if (!line.isEmpty()) {
                                String[] splits = line.split(" ", 2);
                                String command = splits[0];
                                String param;
                                if (splits.length == 1) {
                                    param = "";
                                } else {
                                    param = splits[1].trim();
                                }
                                repl.command(command, param);
                            }
                        } catch (NoSuchElementException | IllegalStateException e) {
                            repl.terminate();
                        }
                    }
                }

                @SuppressWarnings("unchecked")
                HashMap<String, Object> finalVars = (HashMap<String, Object>) heap.get(Memory.VARIABLES);
                Point initialPos = (Point) finalVars.get("initial position");
                Point finalPos = (Point) finalVars.get("current position");
                float initialBattery = (Float) finalVars.get("initial battery level");
                float finalBattery = (Float) finalVars.get("battery level");
                float distanceTravelled = (Float) finalVars.get("distance travelled");
                
                System.out.println("Initial position: (" + initialPos.getX() + ", " + initialPos.getY() + ")");
                System.out.println("Initial battery: " + initialBattery + "%");
                System.out.println("Final position: (" + finalPos.getX() + ", " + finalPos.getY() + ")");
                System.out.println("Final battery: " + finalBattery + "%");
                System.out.println("Distance travelled: " + distanceTravelled + " units");

                System.out.println("Execution complete!"); 
            } catch (ParseCancellationException e) {
                System.err.println("Parser error: " + e.getMessage());
            } catch (RuntimeException e) {
                System.err.println("Runtime error: " + e.getMessage());
            }
        } catch (Exception e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }
}