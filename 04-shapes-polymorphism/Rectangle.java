public class Rectangle extends Shape implements Resizable {
    protected double width, height;

    public Rectangle(double width, double height, String color) {
        super(color);
        requirePositive(width, height);
        this.width = width;
        this.height = height;
    }

    @Override public double area() { return width * height; }
    @Override public double perimeter() { return 2 * (width + height); }
    @Override public String name() { return "Rectangle"; }
    @Override public void resize(double factor) { requirePositive(factor); width *= factor; height *= factor; }
}
