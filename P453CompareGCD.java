

import java.time.LocalDate;
import java.util.Scanner;

/**
 * P453CompareGCD by YOUR NAME on CURRENT_DATE
 * Compares recursive and iterative Euclidean GCD implementations.
 */
public class P453CompareGCD {

    /** Recursive Euclid: gcd(a,b) = gcd(b, a%b); gcd(a,0)=|a|. */
    public static long gcdRec(long a, long b) {
        if (b == 0) { // base case
            return Math.abs(a);
        }
        return gcdRec(b, a % b); // tail recursion
    }

    /** Iterative Euclid using a loop. */
    public static long gcdIter(long a, long b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            long t = a % b; // remainder
            a = b;
            b = t;
        }
        return a; // when b==0, a holds gcd
    }

    public static void main(String[] args) {
        System.out.println("P453CompareGCD by Kelvin Ngeno on " + LocalDate.now());

        Scanner in = new Scanner(System.in);
        System.out.print("Enter a: ");
        long a = in.nextLong();
        System.out.print("Enter b: ");
        long b = in.nextLong();
        in.close();

        long t1 = System.nanoTime();
        long r1 = gcdRec(a, b);
        long t2 = System.nanoTime();

        long t3 = System.nanoTime();
        long r2 = gcdIter(a, b);
        long t4 = System.nanoTime();

        System.out.println("Recursive GCD: " + r1 + "  time(ns): " + (t2 - t1));
        System.out.println("Iterative GCD: " + r2 + "  time(ns): " + (t4 - t3));
        System.out.println("Same result? " + (r1 == r2));
    }
}