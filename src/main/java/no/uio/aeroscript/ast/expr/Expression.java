package no.uio.aeroscript.ast.expr;

import no.uio.aeroscript.type.AeroType;

/*
Base class for all expression nodes in the AST.
Defines the common API for evaluating expressions.
 */
public abstract class Expression {
    public abstract Object evaluate();
    public abstract AeroType inferType();
}
