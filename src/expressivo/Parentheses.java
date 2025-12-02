/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package expressivo;

import java.util.Objects;

/**
 * An immutable expression representing explicit grouping via parentheses.
 * 
 * <p>Rep invariant:
 *   - expression is non-null
 * 
 * <p>Abstraction function:
 *   - Represents the grouped expression stored in this.expression
 *   - Note: While parentheses in concrete syntax don't need to be represented,
 *     this class can be used to explicitly mark grouping when needed for
 *     structural equality decisions or parsing purposes.
 * 
 * <p>Safety from rep exposure:
 *   - All fields are private and final
 *   - expression is an immutable Expression type, so no aliasing issues
 */
public class Parentheses implements Expression {
    
    private final Expression expression;
    
    /**
     * Create a Parentheses expression representing explicit grouping.
     * @param expression the expression to group
     * @throws IllegalArgumentException if expression is null
     */
    public Parentheses(Expression expression) {
        if (expression == null) {
            throw new IllegalArgumentException("Expression cannot be null");
        }
        this.expression = expression;
        checkRep();
    }
    
    /**
     * Get the expression inside the parentheses.
     * @return the grouped expression
     */
    public Expression getExpression() {
        return expression;
    }
    
    /**
     * Check that the representation invariant holds.
     */
    private void checkRep() {
        assert expression != null : "Expression cannot be null";
    }
    
    /**
     * @return a parsable representation of this expression, such that
     * for all e:Expression, e.equals(Expression.parse(e.toString())).
     * Returns a string with parentheses around the inner expression.
     */
    @Override
    public String toString() {
        return "(" + expression.toString() + ")";
    }
    
    /**
     * @param thatObject any object
     * @return true if and only if this and thatObject are structurally-equal
     * Expressions. Two Parentheses expressions are equal if their inner
     * expressions are structurally equal.
     * 
     * Note: Parentheses(expr) equals expr for structural equality, as parentheses
     * don't change the mathematical meaning. However, this implementation treats
     * Parentheses as a distinct variant for structural equality, so Parentheses(expr)
     * only equals Parentheses(expr), not expr itself.
     */
    @Override
    public boolean equals(Object thatObject) {
        if (this == thatObject) return true;
        if (!(thatObject instanceof Parentheses)) return false;
        
        Parentheses that = (Parentheses) thatObject;
        return this.expression.equals(that.expression);
    }
    
    /**
     * @return hash code value consistent with the equals() definition of structural
     * equality, such that for all e1,e2:Expression,
     *     e1.equals(e2) implies e1.hashCode() == e2.hashCode()
     */
    @Override
    public int hashCode() {
        return Objects.hash(expression);
    }
}


