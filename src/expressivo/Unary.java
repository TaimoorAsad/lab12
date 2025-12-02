/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package expressivo;

import java.util.Objects;

/**
 * An immutable expression representing a unary operation on a single expression.
 * 
 * <p>Rep invariant:
 *   - operand is non-null
 *   - operator is non-null and non-empty
 * 
 * <p>Abstraction function:
 *   - Represents the unary operation (operator) applied to the operand expression
 * 
 * <p>Safety from rep exposure:
 *   - All fields are private and final
 *   - operand is an immutable Expression type, so no aliasing issues
 *   - operator is an immutable String, so no aliasing issues
 */
public class Unary implements Expression {
    
    private final Expression operand;
    private final String operator;
    
    /**
     * Create a Unary expression representing a unary operation applied to an operand.
     * @param operator the unary operator (e.g., "-" for negation)
     * @param operand the expression to apply the operator to
     * @throws IllegalArgumentException if operand is null or operator is null/empty
     */
    public Unary(String operator, Expression operand) {
        if (operand == null) {
            throw new IllegalArgumentException("Operand cannot be null");
        }
        if (operator == null || operator.isEmpty()) {
            throw new IllegalArgumentException("Operator cannot be null or empty");
        }
        this.operator = operator;
        this.operand = operand;
        checkRep();
    }
    
    /**
     * Get the operator of this unary expression.
     * @return the operator string
     */
    public String getOperator() {
        return operator;
    }
    
    /**
     * Get the operand of this unary expression.
     * @return the operand expression
     */
    public Expression getOperand() {
        return operand;
    }
    
    /**
     * Check that the representation invariant holds.
     */
    private void checkRep() {
        assert operand != null : "Operand cannot be null";
        assert operator != null : "Operator cannot be null";
        assert !operator.isEmpty() : "Operator cannot be empty";
    }
    
    /**
     * @return a parsable representation of this expression, such that
     * for all e:Expression, e.equals(Expression.parse(e.toString())).
     * Returns a string with the operator followed by the operand in parentheses.
     */
    @Override
    public String toString() {
        return operator + "(" + operand.toString() + ")";
    }
    
    /**
     * @param thatObject any object
     * @return true if and only if this and thatObject are structurally-equal
     * Expressions. Two Unary expressions are equal if they have the same operator
     * and their operands are structurally equal.
     */
    @Override
    public boolean equals(Object thatObject) {
        if (this == thatObject) return true;
        if (!(thatObject instanceof Unary)) return false;
        
        Unary that = (Unary) thatObject;
        return this.operator.equals(that.operator) && this.operand.equals(that.operand);
    }
    
    /**
     * @return hash code value consistent with the equals() definition of structural
     * equality, such that for all e1,e2:Expression,
     *     e1.equals(e2) implies e1.hashCode() == e2.hashCode()
     */
    @Override
    public int hashCode() {
        return Objects.hash(operator, operand);
    }
}


