package no.uio.aeroscript.type;

import no.uio.aeroscript.ast.expr.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/*
Unit tests for the type inference component of the language.
Ensures expressions produce the expected inferred types.
 */
class TypeInferenceTest {
    
    @Test
    void numberHasNumType() {
        Expression num = new NumberExpression(5.0f);
        assertEquals(AeroType.NUM, num.inferType());
    }
    
    @Test
    void pointWithNumsHasPointType() {
        Expression x = new NumberExpression(1.0f);
        Expression y = new NumberExpression(2.0f);
        Expression point = new PointExpression(x, y);
        assertEquals(AeroType.POINT, point.inferType());
    }
    
    @Test
    void pointWithPointFails() {
        Expression innerPoint = new PointExpression(new NumberExpression(1.0f), new NumberExpression(2.0f));
        Expression badPoint = new PointExpression(new NumberExpression(5.0f), innerPoint);
        
        assertThrows(TypeError.class, () -> badPoint.inferType());
    }
    
    @Test
    void rangeHasNumType() {
        Expression range = new RangeExpression(new NumberExpression(1.0f), new NumberExpression(10.0f));
        assertEquals(AeroType.NUM, range.inferType());
    }
    
    @Test
    void negateNumWorks() {
        Expression num = new NumberExpression(5.0f);
        Expression negNum = new NegNumberExpression(num);
        assertEquals(AeroType.NUM, negNum.inferType());
    }
    
    @Test
    void numPlusNumIsNum() {
        Expression sum = new OperationExpression("SUM", new NumberExpression(2.0f), new NumberExpression(3.0f));
        assertEquals(AeroType.NUM, sum.inferType());
    }
    
    @Test
    void pointPlusPointIsPoint() {
        Expression p1 = new PointExpression(new NumberExpression(1.0f), new NumberExpression(2.0f));
        Expression p2 = new PointExpression(new NumberExpression(3.0f), new NumberExpression(4.0f));
        Expression sum = new OperationExpression("SUM", p1, p2);
        assertEquals(AeroType.POINT, sum.inferType());
    }
    
    @Test
    void numPlusPointFails() {
        Expression num = new NumberExpression(5.0f);
        Expression point = new PointExpression(new NumberExpression(1.0f), new NumberExpression(2.0f));
        Expression badSum = new OperationExpression("SUM", num, point);
        
        assertThrows(TypeError.class, () -> badSum.inferType());
    }
    
    @Test
    void pointTimesNumIsPoint() {
        Expression point = new PointExpression(new NumberExpression(1.0f), new NumberExpression(2.0f));
        Expression scalar = new NumberExpression(3.0f);
        Expression result = new OperationExpression("MUL", point, scalar);
        assertEquals(AeroType.POINT, result.inferType());
    }
}
