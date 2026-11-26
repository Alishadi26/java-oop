/** Not Resizable on purpose: shows that interfaces are opt-in. */
public class Triangle extends Shape {
    private final double a, b, c;

    public Triangle(double a, double b, double c, String color) {
        super(color);
        requirePositive(a, b, c);
        if (a + b <= c || a + c <= b || b + c <= a)
            throw new IllegalArgumentException("Sides violate the triangle inequality");
        this.a = a; this.b = b; this.c = c;
    }

    /** Heron's formula. */
    @Override public double area() {
        double s = perimeter() / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }
    @Override public double perimeter() { return a + b + c; }
    @Override public String name() { return "Triangle"; }
}
