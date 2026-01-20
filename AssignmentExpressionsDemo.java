public class AssignmentExpressionsDemo {
    public static void main(String[] args) {
        int x;
        System.out.println("Result of (x = 1): " + (x = 1)); // prints 1
        // chained assignment
        int i, j, k;
        i = j = k = 10;
        System.out.println(i + " " + j + " " + k); // prints 10 10 10
        // illegal assignment example (commented)
        // 1 = x; // compile-time error
    }
}
