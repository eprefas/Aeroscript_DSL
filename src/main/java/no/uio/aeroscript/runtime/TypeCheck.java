package no.uio.aeroscript.runtime;

import no.uio.aeroscript.antlr.AeroScriptBaseVisitor;
import no.uio.aeroscript.antlr.AeroScriptParser.ActionStatementContext;
import no.uio.aeroscript.antlr.AeroScriptParser.AscendActionContext;
import no.uio.aeroscript.antlr.AeroScriptParser.DescendActionContext;
import no.uio.aeroscript.antlr.AeroScriptParser.MoveActionContext;
import no.uio.aeroscript.antlr.AeroScriptParser.MinusExpContext;
import no.uio.aeroscript.antlr.AeroScriptParser.NegExpContext;
import no.uio.aeroscript.antlr.AeroScriptParser.NumExpContext;
import no.uio.aeroscript.antlr.AeroScriptParser.PlusExpContext;
import no.uio.aeroscript.antlr.AeroScriptParser.PointExpContext;
import no.uio.aeroscript.antlr.AeroScriptParser.ProgramContext;
import no.uio.aeroscript.antlr.AeroScriptParser.RandomExpContext;
import no.uio.aeroscript.antlr.AeroScriptParser.TimesExpContext;
import no.uio.aeroscript.antlr.AeroScriptParser.TurnActionContext;
import no.uio.aeroscript.ast.expr.Expression;
import no.uio.aeroscript.ast.expr.NegNumberExpression;
import no.uio.aeroscript.ast.expr.NumberExpression;
import no.uio.aeroscript.ast.expr.OperationExpression;
import no.uio.aeroscript.ast.expr.PointExpression;
import no.uio.aeroscript.ast.expr.RangeExpression;
import no.uio.aeroscript.type.AeroType;
import no.uio.aeroscript.type.TypeError;

/* 
Performs static type checking by visiting the AST and verifying that expressions 
have the expected types.Throws TypeError on type mismatches.
 */
public class TypeCheck extends AeroScriptBaseVisitor<Object> {

    public void check(ProgramContext program) {
        visit(program);
    }

    @Override
    public Object visitActionStatement(ActionStatementContext ctx) {
        visit(ctx.action());

        if (ctx.FOR() != null) {
            Expression duration = (Expression) visit(ctx.duration);
            ensureNumeric(duration, "Duration must be Num");
        }
        if (ctx.AT() != null && ctx.SPEED() != null) {
            Expression speed = (Expression) visit(ctx.speed);
            ensureNumeric(speed, "Speed must be Num");
        }
        return null;
    }

    @Override
    public Object visitMoveAction(MoveActionContext ctx) {
        if (ctx.acMove().point() != null) {
            Expression xExpression = (Expression) visit(ctx.acMove().point().expression(0));
            Expression yExpression = (Expression) visit(ctx.acMove().point().expression(1));
            ensureNumeric(xExpression, "Move to point X coordinate must be Num");
            ensureNumeric(yExpression, "Move to point Y coordinate must be Num");
        }
        return null;
    }

    @Override
    public Object visitTurnAction(TurnActionContext ctx) {
        Expression angle = (Expression) visit(ctx.acTurn().expression());
        ensureNumeric(angle, "Turn angle must be Num");
        return null;
    }

    @Override
    public Object visitAscendAction(AscendActionContext ctx) {
        Expression distance = (Expression) visit(ctx.acAscend().expression());
        ensureNumeric(distance, "Ascend distance must be Num");
        return null;
    }

    @Override
    public Object visitDescendAction(DescendActionContext ctx) {
        if (ctx.acDescend().GROUND() == null) {
            Expression distance = (Expression) visit(ctx.acDescend().expression());
            ensureNumeric(distance, "Descend distance must be Num");
        }
        return null;
    }

    // __________________ Expression visitors (minimal for type checking) __________________

    @Override
    public Expression visitPlusExp(PlusExpContext ctx) {
        Expression left = (Expression) visit(ctx.expression(0));
        Expression right = (Expression) visit(ctx.expression(1));
        Expression result = new OperationExpression("SUM", left, right);
        result.inferType(); // Type check happens here
        return result;
    }

    @Override
    public Expression visitMinusExp(MinusExpContext ctx) {
        Expression left = (Expression) visit(ctx.expression(0));
        Expression right = (Expression) visit(ctx.expression(1));
        Expression result = new OperationExpression("SUB", left, right);
        result.inferType(); 
        return result;
    }

    @Override
    public Expression visitTimesExp(TimesExpContext ctx) {
        Expression left = (Expression) visit(ctx.expression(0));
        Expression right = (Expression) visit(ctx.expression(1));
        Expression result = new OperationExpression("MUL", left, right);
        result.inferType(); 
        return result;
    }

    @Override
    public Expression visitNumExp(NumExpContext ctx) {
        return new NumberExpression(Float.parseFloat(ctx.NUMBER().getText()));
    }

    @Override
    public Expression visitNegExp(NegExpContext ctx) {
        Expression expr = new NegNumberExpression((Expression) visit(ctx.expression()));
        expr.inferType(); 
        return expr;
    }

    @Override
    public Expression visitPointExp(PointExpContext ctx) {
        Expression left = (Expression) visit(ctx.point().expression(0));
        Expression right = (Expression) visit(ctx.point().expression(1));
        Expression result = new PointExpression(left, right);
        result.inferType(); 
        return result;
    }

    @Override
    public Expression visitRandomExp(RandomExpContext ctx) {
        if (ctx.range() != null) {
            Expression left = (Expression) visit(ctx.range().expression(0));
            Expression right = (Expression) visit(ctx.range().expression(1));
            Expression result = new RangeExpression(left, right);
            result.inferType(); 
            return result;
        }
        Expression defaultRange = new RangeExpression(new NumberExpression(0f), new NumberExpression(1f));
        defaultRange.inferType();
        return defaultRange;
    }

    private void ensureNumeric(Expression expression, String message) {
        if (expression.inferType() != AeroType.NUM) {
            throw new TypeError(message);
        }
    }
}
