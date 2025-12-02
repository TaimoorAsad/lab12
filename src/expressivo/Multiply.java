/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package expressivo;

import java.util.Objects;

/**
 * An immutable expression representing the multiplication of two expressions.
 * 
 * <p>Rep invariant:
 *   - left and right are non-null
 * 
 * <p>Abstraction function:
 *   - Represents the product of left and right expressions
 * 
 * <p>Safety from rep exposure:
 *   - All fields are private and final
 *   - left and right are immutable Expression types, so no aliasing issues
 */
public class Multiply implements Expression {
    
    private final Expression left;
    private final Expression right;
    
    /**
     * Create a Multiply expression representing the product of left and right.
     * @param left the left operand
     * @param right the right operand
     * @throws IllegalArgumentException if left or right is null
     */
    public Multiply(Expression left, Expression right) {
        if (left == null || right == null) {
            throw new IllegalArgumentException("Operands cannot be null");
        }
        this.left = left;
        this.right = right;
        checkRep();
    }
    
    /**
     * Get the left operand of this multiplication.
     * @return the left expression
     */
    public Expression getLeft() {
        return left;
    }
    
    /**
     * Get the right operand of this multiplication.
     * @return the right expression
     */
    public Expression getRight() {
        return right;
    }
    
    /**
     * Check that the representation invariant holds.
     */
    private void checkRep() {
        assert left != null : "Left operand cannot be null";
        assert right != null : "Right operand cannot be null";
    }
    
    /**
     * @return a parsable representation of this expression, such that
     * for all e:Expression, e.equals(Expression.parse(e.toString())).
     * Returns a string with parentheses around the entire expression for clarity.
     */
    @Override
    public String toString() {
        return "(" + left.toString() + " * " + right.toString() + ")";
    }
    
    /**
     * @param thatObject any object
     * @return true if and only if this and thatObject are structurally-equal
     * Expressions. Two Multiply expressions are equal if their left and right
     * operands are structurally equal in the same order.
     */
    @Override
    public boolean equals(Object thatObject) {
        if (this == thatObject) return true;
        if (!(thatObject instanceof Multiply)) return false;
        
        Multiply that = (Multiply) thatObject;
        return this.left.equals(that.left) && this.right.equals(that.right);
    }
    
    /**
     * @return hash code value consistent with the equals() definition of structural
     * equality, such that for all e1,e2:Expression,
     *     e1.equals(e2) implies e1.hashCode() == e2.hashCode()
     */
    @Override
    public int hashCode() {
        return Objects.hash(left, right);
    }
}


