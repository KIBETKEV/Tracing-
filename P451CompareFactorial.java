
import java.time.LocalDate;
import java.util.Scanner;

/**
 * P451CompareFactorial by YOUR NAME on CURRENT_DATE
 * Compares iterative and recursive factorial implementations for value and time.
 */
public class P451CompareFactorial {

    /** Recursive factorial with long return. Assumes n>=0 and small enough to fit in long. */
    public static long factRec(int n) {
        if (n <= 1) { // base case: 0! and 1! are 1
            return 1L;
        }
        return n * factRec(n - 1); // recursive step
    }

    /** Iterative factorial with long return. */
    public static long factIter(int n) {
        long res = 1L;
        for (int k = 2; k <= n; k++) {
            res *= k; // accumulate product
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println("P451CompareFactorial by Kelvin Ngeno on " + LocalDate.now());

        Scanner in = new Scanner(System.in);
        System.out.print("Enter n (0..20 recommended): ");
        int n = in.nextInt();
        in.close();

        // Time recursive
        long t1 = System.nanoTime();
        long r1 = factRec(n);
        long t2 = System.nanoTime();

        // Time iterative
        long t3 = System.nanoTime();
        long r2 = factIter(n);
        long t4 = System.nanoTime();

        System.out.println("Recursive factorial: " + r1 + "  time(ns): " + (t2 - t1));
        System.out.println("Iterative factorial: " + r2 + "  time(ns): " + (t4 - t3));
        System.out.println("Same result? " + (r1 == r2));
    }
}