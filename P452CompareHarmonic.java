
import java.time.LocalDate;
import java.util.Scanner;

/**
 * P452CompareHarmonic by YOUR NAME on CURRENT_DATE
 * Compares iterative and recursive implementations of the harmonic number Hn.
 */
public class P452CompareHarmonic {

    /** Recursive H(n) = H(n-1) + 1/n with base H(1)=1. */
    public static double hRec(int n) {
        if (n <= 1) {
            return 1.0;
        }
        return hRec(n - 1) + 1.0 / n; // recursive expansion
    }

    /** Iterative H(n) accumulation from 1..n. */
    public static double hIter(int n) {
        double sum = 0.0;
        for (int k = 1; k <= n; k++) {
            sum += 1.0 / k; // add each term
        }
        return sum;
    }

    public static void main(String[] args) {
        System.out.println("P452CompareHarmonic by Kelvin Ngeno on " + LocalDate.now());

        Scanner in = new Scanner(System.in);
        System.out.print("Enter n (>=1): ");
        int n = in.nextInt();
        in.close();

        long t1 = System.nanoTime();
        double r1 = hRec(n);
        long t2 = System.nanoTime();

        long t3 = System.nanoTime();
        double r2 = hIter(n);
        long t4 = System.nanoTime();

        System.out.printf("Recursive H(%d)=%.10f  time(ns): %d%n", n, r1, (t2 - t1));
        System.out.printf("Iterative H(%d)=%.10f  time(ns): %d%n", n, r2, (t4 - t3));
        System.out.println("Close (|Δ|<1e-12)? " + (Math.abs(r1 - r2) < 1e-12));
    }
}