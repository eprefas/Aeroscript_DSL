package no.uio.aeroscript.ast.expr;

import no.uio.aeroscript.type.AeroType;
import no.uio.aeroscript.type.Point;
import no.uio.aeroscript.type.TypeError;

/*
AST expression representing the negation of a numeric expression.
Evaluates to the negative value of the inner expression.
 */
public class NegNumberExpression extends Expression {
    private final Expression val;
    public NegNumberExpression(Expression val) { this.val = val;}

    @Override
    public Object evaluate(){
        Object tmp = this.val.evaluate();
        if (tmp instanceof Float val) {
            return - val ;
        } else if (tmp instanceof Point p) {
            return new Point(-p.getX(), -p.getY());
        } else {
            throw new IllegalArgumentException("Wanted a Number or Point, got " + tmp);
        }
    }
    
    @Override
    public AeroType inferType() {
        AeroType subType = val.inferType();
        if (subType == AeroType.RANGE) {
            throw new TypeError("Cannot negate a range");
        }
        return subType;
    }
}
