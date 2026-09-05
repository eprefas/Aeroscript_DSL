# AeroScript

This project is a small interpreter and runtime environment for AeroScript, a domain-specific language designed to describe missions and movement for drones. 
It includes the language grammar (ANTLR4), an AST representation, a static type checker, and an interpreter that handles modes and events, along with a simple REPL for 
interactive control and testing. The goal of the project is to make it easy to write, validate, and run small mission programs, while also demonstrating event-driven 
mode transitions such as message handling and emergency landings

## 1. Run the test program

The main example program is located at `src/test/resources/program.aero`. It defines several modes and transitions between them, including ascending, moving to random points, turning, descending, and returning to base. There are also additonal testprograms like `battery_test.aero` and `edge_cases.aero`

Run the automated Java tests with:

```bash
./gradlew test
```

To build and run `program.aero` directly, use:

```bash
./gradlew run --args="src/test/resources/program.aero"
```

The program is type checked before execution. After the program has finished, the application prints information about the initial and final position, battery usage, and distance travelled, then starts the REPL. `program.aero` does not define any message reactions, so commands such as `message launch` have no registered listener in this program.

The program can also be run from a packaged JAR:

```bash
./gradlew shadowJar
java -jar build/libs/aeroscript-1.0-all.jar src/test/resources/program.aero
```

Optional arguments can be used to set the battery level and initial position:

```bash
./gradlew run --args="src/test/resources/program.aero -b 80 -p 10 20"
```

`-b` sets the initial battery level, and `-p` sets the initial x and y coordinates.

## 2. Use the REPL

The REPL (Read-Eval-Print Loop) starts after the `custom_message_test.aero` program has been parsed, type checked, and executed. Enter a command at the `MO>` prompt. For `message <name>` to trigger an action, the `.aero` file must define a message reaction, for example in its initial mode:

```aero
-> MissionControl {
	on message [launch] -> TakeOffLand
	on message [abort] -> EmergencyLanding
	on message [scan] -> ScanArea
	on message [die] -> GoToHeaven
}
```

You can test these reactions with the included file:

```bash
./gradlew run --args="src/test/resources/custom_message_test.aero"
```

After the program starts, use `message launch`, `message abort`, `message scan`, or `message die` in the REPL. Each message activates the corresponding mode. If no reaction is registered for a message, the REPL reports that no reaction was found.

Available commands:

| Command | Description |
| --- | --- |
| `help` | Lists the available commands and their parameters. |
| `message <name>` | Sends a message and triggers the listener with that name. |
| `info` | Prints the current interpreter heap, including stored variables. |
| `obstacle` | Manually triggers an obstacle event. |
| `exit` | Terminates the REPL. |

Examples:

```text
MO> help
MO> info
MO> message launch
MO> message scan
MO> obstacle
MO> exit
```

`message` is useful for testing event-driven behavior. If the program has a listener registered for the supplied message, that listener is executed. The `obstacle` command performs the same kind of manual event trigger for obstacle handling. Every command reports how long its execution took. The REPL ends when `exit` is entered, after which the final drone statistics are printed.
