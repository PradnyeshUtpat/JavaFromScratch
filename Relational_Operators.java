public class Relational_Operators {
    public static void main(String[] args) {
        int a = 5;
        int b = 10;

        // Equal to
        System.out.println("Equal to: " + (a == b));  // false

        // Not equal to
        System.out.println("Not equal to: " + (a != b));  // true

        // Greater than
        System.out.println("Greater than: " + (a > b));  // false

        // Less than
        System.out.println("Less than: " + (a < b));  // true

        // Greater than or equal to
        System.out.println("Greater than or equal to: " + (a >= b));  // false

        // Less than or equal to
        System.out.println("Less than or equal to: " + (a <= b));  // true

        System.out.println("Some cool examples of relational operators");
        int n = 6;
        double g = 6.0;
        System.out.println(n==g);
        System.out.println(g==n);

        int p = 45;
        long p1 = 45L;
        System.out.println(p==p1);
        System.out.println(p1==p);

        System.out.println(0.1f == 0.1);  // false!
        // 0.1f promoted to double is 0.10000000149011612
        // 0.1 as a double is         0.10000000000000000

        System.out.println(0.5f == 0.5);  // true (powers of 2 are exact in binary)
        /*
         * Why 0.5f == 0.5 is true:
         * 0.5 is 1/2, which is an exact power of 2. In binary, it is simply 0.1 —
         * it terminates immediately with no repeating digits.
         * Both float and double store 0.5 with 100% precision.
         * When 0.5f is widened to double, it is still exact 0.5, so 0.5f == 0.5
         * evaluates to true. (The same is true for 0.25, 0.75, 0.125, etc.)
         *
         * Why 0.1f == 0.1 is false:
         * 0.1 is 1/10. You cannot build 1/10 cleanly out of halves, quarters, and
         * eighths — just like 1/3 in decimal, it repeats forever in binary:
         *   0.000110011001100110011...
         * Because memory is finite, both types have to chop it off and round it:
         * - float (32-bit) has less space (~7 digits of precision), so it cuts off
         *   early and rounds to 0.10000000149011612.
         * - double (64-bit) has more space (~15-16 digits of precision), so it keeps
         *   a much closer approximation: 0.10000000000000000555...
         * When Java evaluates 0.1f == 0.1, it widens 0.1f to a double by padding
         * the extra bits with zeros — it cannot recover the lost precision.
         * It ends up comparing two different approximations, returning false.
         */
    }
}
