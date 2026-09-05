package no.uio.aeroscript.ast.expr;

import no.uio.aeroscript.type.AeroType;
import no.uio.aeroscript.type.Point;
import no.uio.aeroscript.type.TypeError;

/*
Represents a binary operation expression (e.g. addition, subtraction).
Performs the operation on two operand expressions during evaluation.
 */
public class OperationExpression extends Expression {
    private final String operation;
    private final Expression left;
    private final Expression right;

    public OperationExpression(String operation, Expression left, Expression right) {
        this.operation = operation;
        this.left = left;
        this.right = right;
    }

    @Override
    public Object evaluate() {
        Object val1 = left.evaluate();
        Object val2 = right.evaluate();
        
        return switch (operation) {
            case "PLUS", "SUM" -> {
                if (val1 instanceof Float f1 && val2 instanceof Float f2) {
                    yield f1 + f2;
                } else if (val1 instanceof Point p1 && val2 instanceof Point p2) {
                    yield new Point(p1.getX() + p2.getX(), p1.getY() + p2.getY());
                } else {
                    throw new IllegalArgumentException("Invalid operands for addition");
                }
            }
            case "MINUS", "SUB" -> {
                if (val1 instanceof Float f1 && val2 instanceof Float f2) {
                    yield f1 - f2;
                } else if (val1 instanceof Point p1 && val2 instanceof Point p2) {
                    yield new Point(p1.getX() - p2.getX(), p1.getY() - p2.getY());
                } else {
                    throw new IllegalArgumentException("Invalid operands for subtraction");
                }
            }
            case "TIMES", "MUL" -> {
                if (val1 instanceof Float f1 && val2 instanceof Float f2) {
                    yield f1 * f2;
                } else if (val1 instanceof Point p && val2 instanceof Float f) {
                    yield new Point(p.getX() * f, p.getY() * f);
                } else if (val1 instanceof Float f && val2 instanceof Point p) {
                    yield new Point(p.getX() * f, p.getY() * f);
                } else {
                    throw new IllegalArgumentException("Invalid operands for multiplication");
                }
            }
            case "DIV" -> ((Float) val1) / ((Float) val2);
            case "MOD" -> ((Float) val1) % ((Float) val2);
            case "NEG" -> -((Float) val1);
            case "RANDOM" -> {
                float f1 = (Float) val1, f2 = (Float) val2;
                float min = Math.min(f1, f2), max = Math.max(f1, f2);
                yield min + (float)Math.random() * (max - min);
            }
            case "POINT" -> new Point((Float) val1, (Float) val2);
            default -> throw new IllegalArgumentException("Invalid operation: " + operation);
        };
    }
    
    @Override
    public AeroType inferType() {
        AeroType leftType = left.inferType();
        AeroType rightType = right.inferType();
        
        return switch (operation) {
            case "PLUS", "SUM", "MINUS", "SUB" -> {
                if (leftType == AeroType.NUM && rightType == AeroType.NUM) {
                    yield AeroType.NUM;
                } else if (leftType == AeroType.POINT && rightType == AeroType.POINT) {
                    yield AeroType.POINT;
                } else {
                    throw new TypeError("Invalid operands for +/-: " + leftType + " and " + rightType);
                }
            }
            case "TIMES", "MUL" -> {
                if (leftType == AeroType.NUM && rightType == AeroType.NUM) {
                    yield AeroType.NUM;
                } else if ((leftType == AeroType.POINT && rightType == AeroType.NUM) ||
                           (leftType == AeroType.NUM && rightType == AeroType.POINT)) {
                    yield AeroType.POINT;
                } else {
                    throw new TypeError("Invalid operands for *: " + leftType + " and " + rightType);
                }
            }
            default -> AeroType.NUM;
        };
    }
}
