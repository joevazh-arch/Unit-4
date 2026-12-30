import java.util.Scanner;

public class QuadraticFormula {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Please enter a: ");
        double a = scanner.nextDouble();
        System.out.println("Please enter b: ");
        double b = scanner.nextDouble();
        System.out.println("Please enter c: ");
        double c = scanner.nextDouble();

        double discriminant = (b * b) - (4 * a * c);
        if (discriminant > 0.0) {
            double solutionOne = (-b + Math.sqrt(discriminant)) / (2 * a);
            double solutionTwo = (-b - Math.sqrt(discriminant)) / (2 * a);
            System.out.println("Solution 1: " + solutionOne);
            System.out.println("Solution 2: " + solutionTwo);
        } else if (discriminant == 0.0) {
            double solution = -b / (2 * a);
            System.out.println("Solution: " + solution);
        } else {
            System.out.println("No real solution");
        }
    scanner.close();
    }
}