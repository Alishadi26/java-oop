/** Inheritance: a Square IS-A Rectangle with equal sides, so it reuses everything. */
public class Square extends Rectangle {
    public Square(double side, String color) { super(side, side, color); }

    @Override public String name() { return "Square"; }
}
