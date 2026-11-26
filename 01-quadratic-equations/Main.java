import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a, b, c: ");
        double a = in.nextDouble(), b = in.nextDouble(), c = in.nextDouble();

        QuadraticEquation eq;
        try {
            eq = new QuadraticEquation(a, b, c);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return;
        }

        System.out.println("Equation: " + eq);
        switch (eq.getNumberOfRealRoots()) {
            case 2 -> System.out.printf("The roots are %.4f and %.4f%n", eq.getRoot1(), eq.getRoot2());
            case 1 -> System.out.printf("The root is %.4f%n", eq.getRoot1());
            default -> System.out.println("The equation has no real roots");
        }
    }
}
