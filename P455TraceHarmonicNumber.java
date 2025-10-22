

import java.time.LocalDate;
import java.util.Scanner;

/**
 * P455TraceHarmonicNumber by YOUR NAME on CURRENT_DATE
 * Traces the recursive evaluation of the harmonic number Hn.
 */
public class P455TraceHarmonicNumber {

    /** H(n) = H(n-1) + 1/n with trace, base H(1)=1. */
    public static double hTrace(int n, String indent) {
        System.out.printf("%sH(%d)?%n", indent, n);
        if (n <= 1) {
            System.out.printf("%sreturn 1.0%n", indent);
            return 1.0;
        }
        double prev = hTrace(n - 1, indent + "  ");            // expand left side
        double res  = prev + 1.0 / n;                          // combine when unwinding
        System.out.printf("%sreturn H(%d) + 1/%d = %.10f + %.10f = %.10f%n",
                indent, n - 1, n, prev, 1.0 / n, res);
        return res;
    }

    public static void main(String[] args) {
        System.out.println("P455TraceHarmonicNumber by Kelvin Ngeno on " + LocalDate.now());
        Scanner in = new Scanner(System.in);
        System.out.print("Enter n (>=1): ");
        int n = in.nextInt();
        in.close();

        System.out.println("--- TRACE START ---");
        double res = hTrace(n, "");
        System.out.println("--- TRACE END ---");
        System.out.printf("H(%d) = %.10f%n", n, res);
    }
}