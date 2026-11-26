/**
 * Models a quadratic equation  a·x² + b·x + c = 0.
 * Concepts: encapsulation (private fields + getters), derived values computed on demand.
 */
public class QuadraticEquation {
    private final double a, b, c;

    public QuadraticEquation(double a, double b, double c) {
        if (a == 0) throw new IllegalArgumentException("'a' must not be 0 (that's a linear equation)");
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double getA() { return a; }
    public double getB() { return b; }
    public double getC() { return c; }

    /** b² − 4ac: positive → two real roots, zero → one, negative → none. */
    public double getDiscriminant() { return b * b - 4 * a * c; }

    public int getNumberOfRealRoots() {
        double d = getDiscriminant();
        return d > 0 ? 2 : d == 0 ? 1 : 0;
    }

    /** (−b + √d) / 2a, or 0 when there are no real roots. */
    public double getRoot1() {
        double d = getDiscriminant();
        return d < 0 ? 0 : (-b + Math.sqrt(d)) / (2 * a);
    }

    /** (−b − √d) / 2a, or 0 when there are no real roots. */
    public double getRoot2() {
        double d = getDiscriminant();
        return d < 0 ? 0 : (-b - Math.sqrt(d)) / (2 * a);
    }

    @Override
    public String toString() {
        return String.format("%.2fx² %+.2fx %+.2f = 0", a, b, c);
    }
}
