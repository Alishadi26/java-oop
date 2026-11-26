import java.util.*;

public class Tests {
    static int passed = 0;
    static void check(boolean ok, String name) { if (!ok) throw new AssertionError("FAILED: " + name); passed++; }
    static boolean close(double x, double y) { return Math.abs(x - y) < 1e-9; }

    public static void main(String[] args) {
        check(close(new Circle(1, null).area(), Math.PI), "circle area");
        check(close(new Rectangle(3, 4, "x").perimeter(), 14), "rectangle perimeter");
        check(close(new Triangle(3, 4, 5, "x").area(), 6), "Heron's formula");
        Square sq = new Square(3, "x");
        check(sq instanceof Rectangle && close(sq.area(), 9), "square is a rectangle");
        Circle c = new Circle(1, "x"); c.resize(3);
        check(close(c.getRadius(), 3), "resize");
        check(!(((Shape) new Triangle(3, 4, 5, "x")) instanceof Resizable), "triangle not resizable");
        List<Shape> l = new ArrayList<>(List.of(new Square(10, "a"), new Circle(1, "b"), new Rectangle(2, 3, "c")));
        Collections.sort(l);
        check(l.get(0) instanceof Circle && l.get(2) instanceof Square, "sorted by area");
        try { new Triangle(1, 2, 10, "x"); check(false, "triangle inequality"); } catch (IllegalArgumentException e) { check(true, "invalid triangle rejected"); }
        try { new Circle(-1, "x"); check(false, "neg radius"); } catch (IllegalArgumentException e) { check(true, "negative radius rejected"); }
        check(new Circle(1, null).getColor().equals("black"), "default color");
        System.out.println("Shapes: " + passed + " checks passed ✅");
    }
}
