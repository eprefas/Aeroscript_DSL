package no.uio.aeroscript.type;
/*
Runtime error used when AeroScript type checking detects an invalid operation.
 */
public class TypeError extends RuntimeException {
    public TypeError(String message) {
        super(message);
    }
}

