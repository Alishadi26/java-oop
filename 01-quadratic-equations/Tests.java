public class Tests {
    static int passed = 0;
    static void check(boolean ok, String name) {
        if (!ok) throw new AssertionError("FAILED: " + name);
        passed++;
    }
    static boolean close(double x, double y) { return Math.abs(x - y) < 1e-9; }

    public static void main(String[] args) {
        QuadraticEquation two = new QuadraticEquation(1, -3, 2);        // (x-1)(x-2)
        check(two.getNumberOfRealRoots() == 2, "two roots");
        check(close(two.getRoot1(), 2) && close(two.getRoot2(), 1), "roots 2 and 1");

        QuadraticEquation one = new QuadraticEquation(1, 2, 1);         // (x+1)²
        check(one.getNumberOfRealRoots() == 1 && close(one.getRoot1(), -1), "double root");

        QuadraticEquation none = new QuadraticEquation(1, 0, 1);        // x² + 1
        check(none.getNumberOfRealRoots() == 0 && none.getRoot1() == 0, "no real roots");

        QuadraticEquation neg = new QuadraticEquation(-2, 0, 8);        // negative a
        check(close(neg.getRoot1(), -2) && close(neg.getRoot2(), 2), "negative a");

        try { new QuadraticEquation(0, 1, 1); check(false, "a=0 rejected"); }
        catch (IllegalArgumentException e) { check(true, "a=0 rejected"); }

        System.out.println("QuadraticEquation: " + passed + " checks passed ✅");
    }
}
