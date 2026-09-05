package no.uio.aeroscript.ast.expr;

import no.uio.aeroscript.type.AeroType;
import no.uio.aeroscript.type.Range;
import no.uio.aeroscript.type.TypeError;

/*
Represents a range expression with start and end values.
Evaluation produces a `Range` object used by loops and similar constructs.
 */
public class RangeExpression extends Expression {
    private final Expression left;
    private final Expression right;

    public RangeExpression(Expression l, Expression r){left = l; right = r;}

    @Override
    public Float evaluate(){
        Object lval = this.left.evaluate();
        Object rval = this.right.evaluate();
        if (lval instanceof Float f1 && rval instanceof Float f2) {
            return new Range(f1,f2).getRandomNumber();
        }
        else throw new IllegalArgumentException("Invalid arguments to arithmetic operation");
    }
    
    @Override
    public AeroType inferType() {
        AeroType leftType = left.inferType();
        AeroType rightType = right.inferType();
        
        if (leftType != AeroType.NUM || rightType != AeroType.NUM) {
            throw new TypeError("Range bounds must be Num");
        }
        
        return AeroType.NUM;
    }
}
