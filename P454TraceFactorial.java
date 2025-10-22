

import java.time.LocalDate;
import java.util.Scanner;

/**
 * P454TraceFactorial by YOUR NAME on CURRENT_DATE
 * Traces the recursive evaluation of factorial with indentation.
 */
public class P454TraceFactorial {

    /** Recursive factorial with printed trace. */
    public static long factTrace(int n, String indent) {
        System.out.printf("%sfact(%d)?%n", indent, n);
        if (n <= 1) {
            System.out.printf("%sreturn 1%n", indent);
            return 1L;
        }
        long sub = factTrace(n - 1, indent + "  "); // recursive call (deeper indent)
        long res = n * sub;                         // combine result on unwind
        System.out.printf("%sreturn %d * %d = %d%n", indent, n, sub, res);
        return res;
    }

    public static void main(String[] args) {
        System.out.println("P454TraceFactorial by Kelvin Ngeno on " + LocalDate.now());
        Scanner in = new Scanner(System.in);
        System.out.print("Enter n (>=0): ");
        int n = in.nextInt();
        in.close();

        System.out.println("--- TRACE START ---");
        long res = factTrace(n, "");
        System.out.println("--- TRACE END ---");
        System.out.println("Result: " + res);
    }
}