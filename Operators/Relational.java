package Operators;

public class Relational {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        // Relational operators
        boolean isEqual = (a == b); // Equal to
        boolean isNotEqual = (a != b); // Not equal to
        boolean isGreaterThan = (a > b); // Greater than
        boolean isLessThan = (a < b); // Less than
        boolean isGreaterThanOrEqual = (a >= b); // Greater than or equal to
        boolean isLessThanOrEqual = (a <= b); // Less than or equal to

        System.out.println("Is a equal to b? " + isEqual);
        System.out.println("Is a not equal to b? " + isNotEqual);
        System.out.println("Is a greater than b? " + isGreaterThan);
        System.out.println("Is a less than b? " + isLessThan);
        System.out.println("Is a greater than or equal to b? " + isGreaterThanOrEqual);
        System.out.println("Is a less than or equal to b? " + isLessThanOrEqual);
    }
    
}
