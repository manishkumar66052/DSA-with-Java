package Operators;

public class Logical {
    public static void main(String[] args) {
        boolean x = true;
        boolean y = false;
        boolean z = true;

        // Logical operators
        boolean andResult = x && y; // Logical AND
        boolean andResult2 = x && z; // Logical AND
        boolean orResult = x || y; // Logical OR
        boolean notResult = !x; // Logical NOT

        System.out.println("Logical AND (x && y): " + andResult);
        System.out.println("Logical AND (x && z): " + andResult2);
        System.out.println("Logical OR (x || y): " + orResult);
        System.out.println("Logical NOT (!x): " + notResult);
    }
    
}
