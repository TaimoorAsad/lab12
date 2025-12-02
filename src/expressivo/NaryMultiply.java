/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package expressivo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * An immutable expression representing the multiplication of two or more expressions (n-ary multiplication).
 * 
 * <p>Rep invariant:
 *   - operands is non-null and contains at least 2 non-null expressions
 * 
 * <p>Abstraction function:
 *   - Represents the product of all expressions in the operands list, in order
 * 
 * <p>Safety from rep exposure:
 *   - All fields are private and final
 *   - operands list is wrapped in Collections.unmodifiableList to prevent modification
 *   - All elements in operands are immutable Expression types, so no aliasing issues
 */
public class NaryMultiply implements Expression {
    
    private final List<Expression> operands;
    
    /**
     * Create a NaryMultiply expression representing the product of multiple expressions.
     * @param operands the list of expressions to multiply (must contain at least 2 elements)
     * @throws IllegalArgumentException if operands is null, contains less than 2 elements,
     *         or contains any null elements
     */
    public NaryMultiply(List<Expression> operands) {
        if (operands == null) {
            throw new IllegalArgumentException("Operands list cannot be null");
        }
        if (operands.size() < 2) {
            throw new IllegalArgumentException("NaryMultiply requires at least 2 operands");
        }
        for (Expression expr : operands) {
            if (expr == null) {
                throw new IllegalArgumentException("Operands list cannot contain null");
            }
        }
        // Create a defensive copy and make it unmodifiable
        this.operands = Collections.unmodifiableList(new ArrayList<>(operands));
        checkRep();
    }
    
    /**
     * Create a NaryMultiply expression from variable arguments.
     * @param operands the expressions to multiply (must be at least 2)
     * @throws IllegalArgumentException if less than 2 operands provided or any is null
     */
    public NaryMultiply(Expression... operands) {
        if (operands == null || operands.length < 2) {
            throw new IllegalArgumentException("NaryMultiply requires at least 2 operands");
        }
        List<Expression> ops = new ArrayList<>();
        for (Expression expr : operands) {
            if (expr == null) {
                throw new IllegalArgumentException("Operands cannot be null");
            }
            ops.add(expr);
        }
        this.operands = Collections.unmodifiableList(ops);
        checkRep();
    }
    
    /**
     * Get the list of operands in this n-ary multiplication.
     * @return an unmodifiable list of expressions being multiplied
     */
    public List<Expression> getOperands() {
        return operands;
    }
    
    /**
     * Check that the representation invariant holds.
     */
    private void checkRep() {
        assert operands != null : "Operands list cannot be null";
        assert operands.size() >= 2 : "NaryMultiply must have at least 2 operands";
        for (Expression expr : operands) {
            assert expr != null : "Operands list cannot contain null";
        }
    }
    
    /**
     * @return a parsable representation of this expression, such that
     * for all e:Expression, e.equals(Expression.parse(e.toString())).
     * Returns a string with parentheses around the entire expression and
     * operands separated by " * ".
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("(");
        for (int i = 0; i < operands.size(); i++) {
            if (i > 0) {
                sb.append(" * ");
            }
            sb.append(operands.get(i).toString());
        }
        sb.append(")");
        return sb.toString();
    }
    
    /**
     * @param thatObject any object
     * @return true if and only if this and thatObject are structurally-equal
     * Expressions. Two NaryMultiply expressions are equal if they have the same
     * number of operands and corresponding operands are structurally equal in order.
     */
    @Override
    public boolean equals(Object thatObject) {
        if (this == thatObject) return true;
        if (!(thatObject instanceof NaryMultiply)) return false;
        
        NaryMultiply that = (NaryMultiply) thatObject;
        if (this.operands.size() != that.operands.size()) {
            return false;
        }
        for (int i = 0; i < this.operands.size(); i++) {
            if (!this.operands.get(i).equals(that.operands.get(i))) {
                return false;
            }
        }
        return true;
    }
    
    /**
     * @return hash code value consistent with the equals() definition of structural
     * equality, such that for all e1,e2:Expression,
     *     e1.equals(e2) implies e1.hashCode() == e2.hashCode()
     */
    @Override
    public int hashCode() {
        return Objects.hash(operands);
    }
}


