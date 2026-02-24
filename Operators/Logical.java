package Operators;

public class Logical {
    public static void main(String[] args) {
        boolean a = true;
        boolean b = false;
        boolean x = true;
        boolean y = false;
        boolean z = true;

        // Logical operators
        boolean result = a && b;
        boolean andResult = x && y; // Logical AND
        boolean andResult2 = x && z; // Logical AND
        boolean orResult = x || y; // Logical OR
        boolean notResult = !x; // Logical NOT

        System.out.println("Logicaland : " + result);
        System.out.println( (3>2) && (5>0));
        System.out.println(" This is Logical or: " + ((3>12) || (50<0)));

        System.out.println("Logical AND (x && y): " + andResult);
        System.out.println("Logical AND (x && z): " + andResult2);
        System.out.println("Logical OR (x || y): " + orResult);
        System.out.println("Logical NOT (!x): " + notResult);
    }
    
}
