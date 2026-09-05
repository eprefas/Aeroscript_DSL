package no.uio.aeroscript.ast.expr;

import no.uio.aeroscript.type.AeroType;
import no.uio.aeroscript.type.Point;
import no.uio.aeroscript.type.TypeError;

/*
Represents a point expression with x and y coordinates.
Used to evaluate and produce `Point` values in the program.
 */
public class PointExpression extends Expression {
    private final Expression left;
    private final Expression right;

    public PointExpression(Expression l, Expression r){left = l; right = r;}

    @Override
    public Point evaluate(){
        Object lval = this.left.evaluate();
        Object rval = this.right.evaluate();
        if (lval instanceof Float f1 && rval instanceof Float f2) {
            return new Point(f1,f2);
        }
        else throw new IllegalArgumentException("Invalid arguments to arithmetic operation");
    }
    
    @Override
    public AeroType inferType() {
        AeroType leftType = left.inferType();
        AeroType rightType = right.inferType();
        
        if (leftType != AeroType.NUM || rightType != AeroType.NUM) {
            throw new TypeError("Point coordinates must be Num");
        }
        
        return AeroType.POINT;
    }
}
