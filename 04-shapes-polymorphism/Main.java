import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Shape> shapes = new ArrayList<>(List.of(
            new Circle(2, "red"),
            new Rectangle(3, 5, "blue"),
            new Square(4, "green"),
            new Triangle(3, 4, 5, "yellow")
        ));

        System.out.println("Original:");
        shapes.forEach(s -> System.out.println("  " + s));

        // Polymorphism: only shapes that CAN resize do so.
        for (Shape s : shapes) if (s instanceof Resizable r) r.resize(2);

        Collections.sort(shapes);              // Comparable → sorted by area
        System.out.println("\nAfter doubling resizable shapes, sorted by area:");
        shapes.forEach(s -> System.out.println("  " + s));

        double total = shapes.stream().mapToDouble(Shape::area).sum();
        System.out.printf("%nTotal area: %.2f%n", total);
    }
}
