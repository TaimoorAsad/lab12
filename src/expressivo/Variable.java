/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package expressivo;

import java.util.Objects;

/**
 * An immutable expression representing a variable.
 * 
 * <p>Rep invariant:
 *   - name is non-null and non-empty
 *   - name contains only letters (case-sensitive)
 * 
 * <p>Abstraction function:
 *   - Represents the variable with name stored in this.name
 * 
 * <p>Safety from rep exposure:
 *   - All fields are private and final
 *   - name is an immutable String, so no aliasing issues
 */
public class Variable implements Expression {
    
    private final String name;
    
    /**
     * Create a Variable expression representing the given variable name.
     * @param name the variable name (must be non-empty and contain only letters)
     * @throws IllegalArgumentException if name is null, empty, or contains non-letter characters
     */
    public Variable(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Variable name cannot be null or empty");
        }
        if (!name.matches("[A-Za-z]+")) {
            throw new IllegalArgumentException("Variable name must contain only letters");
        }
        this.name = name;
        checkRep();
    }
    
    /**
     * Get the name of this variable.
     * @return the variable name
     */
    public String getName() {
        return name;
    }
    
    /**
     * Check that the representation invariant holds.
     */
    private void checkRep() {
        assert name != null : "Variable name cannot be null";
        assert !name.isEmpty() : "Variable name cannot be empty";
        assert name.matches("[A-Za-z]+") : "Variable name must contain only letters";
    }
    
    /**
     * @return a parsable representation of this expression, such that
     * for all e:Expression, e.equals(Expression.parse(e.toString())).
     * Returns the variable name.
     */
    @Override
    public String toString() {
        return name;
    }
    
    /**
     * @param thatObject any object
     * @return true if and only if this and thatObject are structurally-equal
     * Expressions. Two Variable expressions are equal if they have the same name
     * (case-sensitive).
     */
    @Override
    public boolean equals(Object thatObject) {
        if (this == thatObject) return true;
        if (!(thatObject instanceof Variable)) return false;
        
        Variable that = (Variable) thatObject;
        return this.name.equals(that.name);
    }
    
    /**
     * @return hash code value consistent with the equals() definition of structural
     * equality, such that for all e1,e2:Expression,
     *     e1.equals(e2) implies e1.hashCode() == e2.hashCode()
     */
    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}


