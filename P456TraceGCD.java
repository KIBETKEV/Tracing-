
import java.time.LocalDate;
import java.util.Scanner;

/**
 * P456TraceGCD by YOUR NAME on CURRENT_DATE
 * Traces the recursive Euclidean algorithm for GCD.
 */
public class P456TraceGCD {

    /** gcd(a,b) with trace: gcd(a,b)=gcd(b,a%b), gcd(a,0)=|a|. */
    public static long gcdTrace(long a, long b, String indent) {
        System.out.printf("%sgcd(%d, %d)?%n", indent, a, b);
        if (b == 0) {
            long ans = Math.abs(a);
            System.out.printf("%sreturn |%d| = %d%n", indent, a, ans);
            return ans;
        }
        long r = a % b; // remainder before recursive call
        System.out.printf("%s-> recurse gcd(%d, %d) since %d %% %d = %d%n",
                indent, b, r, a, b, r);
        long sub = gcdTrace(b, r, indent + "  "); // go deeper
        System.out.printf("%sreturn %d%n", indent, sub);
        return sub;
    }

    public static void main(String[] args) {
        System.out.println("P456TraceGCD by kelvin Ngeno on " + LocalDate.now());
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a: ");
        long a = in.nextLong();
        System.out.print("Enter b: ");
        long b = in.nextLong();
        in.close();

        System.out.println("--- TRACE START ---");
        long g = gcdTrace(a, b, "");
        System.out.println("--- TRACE END ---");
        System.out.println("gcd = " + g);
    }
}