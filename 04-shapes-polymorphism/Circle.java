public class Circle extends Shape implements Resizable {
    private double radius;

    public Circle(double radius, String color) {
        super(color);
        requirePositive(radius);
        this.radius = radius;
    }

    @Override public double area() { return Math.PI * radius * radius; }
    @Override public double perimeter() { return 2 * Math.PI * radius; }
    @Override public String name() { return "Circle"; }
    @Override public void resize(double factor) { requirePositive(factor); radius *= factor; }

    public double getRadius() { return radius; }
}
