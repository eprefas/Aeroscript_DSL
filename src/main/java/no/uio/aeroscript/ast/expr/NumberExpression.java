package no.uio.aeroscript.ast.expr;

import no.uio.aeroscript.type.AeroType;

/*
A numeric literal in the AST representing a numeric constant.
Evaluates to its numeric value.
 */
public class NumberExpression extends Expression {
    private final Float number;
    public NumberExpression(Float number){ this.number = number;}

    @Override
    public Float evaluate(){
        return this.number;
    }
    
    @Override
    public AeroType inferType() {
        return AeroType.NUM;
    }
}

