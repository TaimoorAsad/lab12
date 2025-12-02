/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package expressivo;

import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Tests for the Expression abstract data type.
 * 
 * <p>Testing strategy:
 *   - Test each concrete variant (Number, Variable, Plus, Multiply)
 *   - Test toString() for each variant
 *   - Test equals() for structural equality
 *   - Test hashCode() consistency with equals()
 *   - Test that expressions with same structure are equal
 *   - Test that expressions with different structure are not equal
 *   - Test integer equality (1.0 equals 1)
 *   - Test that order matters (1+x != x+1)
 *   - Test nested expressions
 */
public class ExpressionTest {

    // Testing strategy
    //   - Partition by expression type: Number, Variable, Plus, Multiply
    //   - Partition by toString() output format
    //   - Partition by equals() cases: same structure, different structure, same value different type
    //   - Partition by hashCode() consistency with equals()
    
    @Test(expected=AssertionError.class)
    public void testAssertionsEnabled() {
        assert false; // make sure assertions are enabled with VM argument: -ea
    }
    
    // Tests for Number
    
    @Test
    public void testNumberToString() {
        Expression num1 = new Number(5);
        assertEquals("5", num1.toString());
        
        Expression num2 = new Number(5.0);
        assertEquals("5", num2.toString());
        
        Expression num3 = new Number(3.14);
        assertEquals("3.14", num3.toString());
        
        Expression num4 = new Number(0);
        assertEquals("0", num4.toString());
        
        Expression num5 = new Number(100);
        assertEquals("100", num5.toString());
    }
    
    @Test
    public void testNumberEquals() {
        Expression num1 = new Number(5);
        Expression num2 = new Number(5.0);
        Expression num3 = new Number(5);
        Expression num4 = new Number(3.14);
        
        // Same value should be equal
        assertTrue(num1.equals(num2));
        assertTrue(num1.equals(num3));
        assertTrue(num2.equals(num3));
        
        // Different values should not be equal
        assertFalse(num1.equals(num4));
        assertFalse(num2.equals(num4));
        
        // Should not equal non-Number
        assertFalse(num1.equals(new Variable("x")));
        assertFalse(num1.equals(null));
    }
    
    @Test
    public void testNumberHashCode() {
        Expression num1 = new Number(5);
        Expression num2 = new Number(5.0);
        Expression num3 = new Number(3.14);
        
        // Equal objects must have same hash code
        assertEquals(num1.hashCode(), num2.hashCode());
        
        // Different values can have different hash codes (but not required)
        // Just verify hashCode doesn't throw
        assertNotNull(num3.hashCode());
    }
    
    // Tests for Variable
    
    @Test
    public void testVariableToString() {
        Expression var1 = new Variable("x");
        assertEquals("x", var1.toString());
        
        Expression var2 = new Variable("abc");
        assertEquals("abc", var2.toString());
        
        Expression var3 = new Variable("X");
        assertEquals("X", var3.toString());
    }
    
    @Test
    public void testVariableEquals() {
        Expression var1 = new Variable("x");
        Expression var2 = new Variable("x");
        Expression var3 = new Variable("y");
        Expression var4 = new Variable("X"); // case-sensitive
        
        // Same name should be equal
        assertTrue(var1.equals(var2));
        
        // Different names should not be equal
        assertFalse(var1.equals(var3));
        
        // Case-sensitive: x != X
        assertFalse(var1.equals(var4));
        
        // Should not equal non-Variable
        assertFalse(var1.equals(new Number(5)));
        assertFalse(var1.equals(null));
    }
    
    @Test
    public void testVariableHashCode() {
        Expression var1 = new Variable("x");
        Expression var2 = new Variable("x");
        Expression var3 = new Variable("y");
        
        // Equal objects must have same hash code
        assertEquals(var1.hashCode(), var2.hashCode());
        
        // Verify hashCode doesn't throw
        assertNotNull(var3.hashCode());
    }
    
    @Test(expected=IllegalArgumentException.class)
    public void testVariableInvalidNameEmpty() {
        new Variable("");
    }
    
    @Test(expected=IllegalArgumentException.class)
    public void testVariableInvalidNameWithNumbers() {
        new Variable("x1");
    }
    
    // Tests for Plus
    
    @Test
    public void testPlusToString() {
        Expression plus1 = new Plus(new Number(1), new Number(2));
        assertEquals("(1 + 2)", plus1.toString());
        
        Expression plus2 = new Plus(new Variable("x"), new Number(5));
        assertEquals("(x + 5)", plus2.toString());
        
        Expression plus3 = new Plus(new Number(1), new Variable("x"));
        assertEquals("(1 + x)", plus3.toString());
    }
    
    @Test
    public void testPlusEquals() {
        Expression plus1 = new Plus(new Number(1), new Number(2));
        Expression plus2 = new Plus(new Number(1), new Number(2));
        Expression plus3 = new Plus(new Number(1), new Number(3));
        Expression plus4 = new Plus(new Number(2), new Number(1)); // different order
        
        // Same structure should be equal
        assertTrue(plus1.equals(plus2));
        
        // Different values should not be equal
        assertFalse(plus1.equals(plus3));
        
        // Different order should not be equal (1+2 != 2+1)
        assertFalse(plus1.equals(plus4));
        
        // Should not equal non-Plus
        assertFalse(plus1.equals(new Number(3)));
        assertFalse(plus1.equals(null));
    }
    
    @Test
    public void testPlusHashCode() {
        Expression plus1 = new Plus(new Number(1), new Number(2));
        Expression plus2 = new Plus(new Number(1), new Number(2));
        
        // Equal objects must have same hash code
        assertEquals(plus1.hashCode(), plus2.hashCode());
    }
    
    @Test(expected=IllegalArgumentException.class)
    public void testPlusNullLeft() {
        new Plus(null, new Number(1));
    }
    
    @Test(expected=IllegalArgumentException.class)
    public void testPlusNullRight() {
        new Plus(new Number(1), null);
    }
    
    // Tests for Multiply
    
    @Test
    public void testMultiplyToString() {
        Expression mult1 = new Multiply(new Number(2), new Number(3));
        assertEquals("(2 * 3)", mult1.toString());
        
        Expression mult2 = new Multiply(new Variable("x"), new Number(5));
        assertEquals("(x * 5)", mult2.toString());
    }
    
    @Test
    public void testMultiplyEquals() {
        Expression mult1 = new Multiply(new Number(2), new Number(3));
        Expression mult2 = new Multiply(new Number(2), new Number(3));
        Expression mult3 = new Multiply(new Number(3), new Number(2)); // different order
        
        // Same structure should be equal
        assertTrue(mult1.equals(mult2));
        
        // Different order should not be equal (2*3 != 3*2 for structural equality)
        assertFalse(mult1.equals(mult3));
        
        // Should not equal non-Multiply
        assertFalse(mult1.equals(new Number(6)));
        assertFalse(mult1.equals(null));
    }
    
    @Test
    public void testMultiplyHashCode() {
        Expression mult1 = new Multiply(new Number(2), new Number(3));
        Expression mult2 = new Multiply(new Number(2), new Number(3));
        
        // Equal objects must have same hash code
        assertEquals(mult1.hashCode(), mult2.hashCode());
    }
    
    @Test(expected=IllegalArgumentException.class)
    public void testMultiplyNullLeft() {
        new Multiply(null, new Number(1));
    }
    
    @Test(expected=IllegalArgumentException.class)
    public void testMultiplyNullRight() {
        new Multiply(new Number(1), null);
    }
    
    // Tests for nested expressions
    
    @Test
    public void testNestedExpressionsToString() {
        Expression nested1 = new Plus(
            new Multiply(new Number(2), new Variable("x")),
            new Number(3)
        );
        assertEquals("((2 * x) + 3)", nested1.toString());
        
        Expression nested2 = new Multiply(
            new Plus(new Number(1), new Number(2)),
            new Variable("y")
        );
        assertEquals("((1 + 2) * y)", nested2.toString());
    }
    
    @Test
    public void testNestedExpressionsEquals() {
        Expression nested1 = new Plus(
            new Multiply(new Number(2), new Variable("x")),
            new Number(3)
        );
        Expression nested2 = new Plus(
            new Multiply(new Number(2), new Variable("x")),
            new Number(3)
        );
        Expression nested3 = new Plus(
            new Multiply(new Number(2), new Variable("x")),
            new Number(4)
        );
        
        // Same nested structure should be equal
        assertTrue(nested1.equals(nested2));
        
        // Different nested values should not be equal
        assertFalse(nested1.equals(nested3));
    }
    
    @Test
    public void testNestedExpressionsHashCode() {
        Expression nested1 = new Plus(
            new Multiply(new Number(2), new Variable("x")),
            new Number(3)
        );
        Expression nested2 = new Plus(
            new Multiply(new Number(2), new Variable("x")),
            new Number(3)
        );
        
        // Equal objects must have same hash code
        assertEquals(nested1.hashCode(), nested2.hashCode());
    }
    
    // Tests for structural equality requirements
    
    @Test
    public void testOrderMatters() {
        // 1 + x should not equal x + 1
        Expression expr1 = new Plus(new Number(1), new Variable("x"));
        Expression expr2 = new Plus(new Variable("x"), new Number(1));
        
        assertFalse(expr1.equals(expr2));
    }
    
    @Test
    public void testIntegerEquality() {
        // x + 1 should equal x + 1.0
        Expression expr1 = new Plus(new Variable("x"), new Number(1));
        Expression expr2 = new Plus(new Variable("x"), new Number(1.0));
        
        assertTrue(expr1.equals(expr2));
        assertEquals(expr1.hashCode(), expr2.hashCode());
    }
    
    @Test
    public void testSameStructureDifferentGrouping() {
        // For n-ary operations, we need to decide on grouping equality
        // Since we represent binary operations, (3+4)+5 and 3+(4+5) are different structures
        Expression expr1 = new Plus(
            new Plus(new Number(3), new Number(4)),
            new Number(5)
        );
        Expression expr2 = new Plus(
            new Number(3),
            new Plus(new Number(4), new Number(5))
        );
        
        // These have different structures, so they are not equal
        // (This is a design choice - the spec says we must choose)
        assertFalse(expr1.equals(expr2));
    }
    
    // Tests for hashCode consistency
    
    @Test
    public void testHashCodeConsistency() {
        // Test that equal expressions have equal hash codes
        Expression[] exprs1 = {
            new Number(5),
            new Number(5.0),
            new Variable("x"),
            new Plus(new Number(1), new Number(2)),
            new Multiply(new Number(2), new Number(3))
        };
        
        Expression[] exprs2 = {
            new Number(5),
            new Number(5.0),
            new Variable("x"),
            new Plus(new Number(1), new Number(2)),
            new Multiply(new Number(2), new Number(3))
        };
        
        for (int i = 0; i < exprs1.length; i++) {
            assertTrue(exprs1[i].equals(exprs2[i]));
            assertEquals(exprs1[i].hashCode(), exprs2[i].hashCode());
        }
    }
}
