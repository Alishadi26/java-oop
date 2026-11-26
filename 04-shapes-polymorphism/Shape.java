/**
 * Abstract base: every shape has a name, area and perimeter, but each computes them differently.
 * Concepts: abstract classes, Comparable, overriding toString / equals.
 */
public abstract class Shape implements Comparable<Shape> {
    private final String color;

    protected Shape(String color) { this.color = color == null ? "black" : color; }

    public abstract double area();
    public abstract double perimeter();
    public abstract String name();

    public String getColor() { return color; }

    /** Shapes sort by area. */
    @Override
    public int compareTo(Shape other) { return Double.compare(area(), other.area()); }

    @Override
    public String toString() {
        return String.format("%-9s %-6s area=%8.2f  perimeter=%7.2f", name(), color, area(), perimeter());
    }

    protected static void requirePositive(double... values) {
        for (double v : values) if (!(v > 0)) throw new IllegalArgumentException("Dimensions must be positive");
    }
}
