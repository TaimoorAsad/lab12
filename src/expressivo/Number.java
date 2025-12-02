/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package expressivo;

import java.util.Objects;

/**
 * An immutable expression representing a numeric literal.
 * 
 * <p>Rep invariant:
 *   - value is a finite number (not NaN, not Infinity)
 * 
 * <p>Abstraction function:
 *   - Represents the numeric value stored in this.value
 * 
 * <p>Safety from rep exposure:
 *   - All fields are private and final
 *   - value is a primitive type (double), so no aliasing issues
 */
public class Number implements Expression {
    
    private final double value;
    
    /**
     * Create a Number expression representing the given numeric value.
     * @param value the numeric value to represent
     */
    public Number(double value) {
        this.value = value;
        checkRep();
    }
    
    /**
     * Get the numeric value of this expression.
     * @return the numeric value
     */
    public double getValue() {
        return value;
    }
    
    /**
     * Check that the representation invariant holds.
     */
    private void checkRep() {
        assert !Double.isNaN(value) : "Number value cannot be NaN";
        assert !Double.isInfinite(value) : "Number value cannot be infinite";
    }
    
    /**
     * @return a parsable representation of this expression, such that
     * for all e:Expression, e.equals(Expression.parse(e.toString())).
     * 
     * For integers that can be represented exactly as doubles, outputs
     * without decimal point. Otherwise outputs with decimal point.
     */
    @Override
    public String toString() {
        // If the value is an integer (within double precision), output without decimal
        if (value == Math.floor(value) && Math.abs(value) <= Long.MAX_VALUE) {
            return String.valueOf((long) value);
        } else {
            return String.valueOf(value);
        }
    }
    
    /**
     * @param thatObject any object
     * @return true if and only if this and thatObject are structurally-equal
     * Expressions. Two Number expressions are equal if they represent the same
     * numeric value. Integers that can be represented exactly as doubles are
     * considered equal (e.g., 1.0 equals 1).
     */
    @Override
    public boolean equals(Object thatObject) {
        if (this == thatObject) return true;
        if (!(thatObject instanceof Number)) return false;
        
        Number that = (Number) thatObject;
        
        // Compare numeric values, considering integer equality
        // Two numbers are equal if they represent the same mathematical value
        return Double.compare(this.value, that.value) == 0;
    }
    
    /**
     * @return hash code value consistent with the equals() definition of structural
     * equality, such that for all e1,e2:Expression,
     *     e1.equals(e2) implies e1.hashCode() == e2.hashCode()
     */
    @Override
    public int hashCode() {
        // Use a consistent hash for numbers that are mathematically equal
        // For integers, normalize to long representation
        if (value == Math.floor(value) && Math.abs(value) <= Long.MAX_VALUE) {
            return Objects.hash((long) value);
        } else {
            return Objects.hash(value);
        }
    }
}


