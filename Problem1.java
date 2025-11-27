import java.util.Scanner;
class Calculator {
        // Method to perform operation
        public double calculate(double a, double b, String operation) {

            switch (operation.toLowerCase()) {
                case "add":
                    return a + b;

                case "subtract":
                    return a - b;

                case "multiply":
                    return a * b;

                case "divide":
                    if (b == 0) {
                        throw new ArithmeticException("Cannot divide by zero!");
                    }
                    return a / b;

                default:
                    throw new IllegalArgumentException("Invalid operation type!");
            }
        }
}

public class Problem1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of a: ");
        double a = sc.nextDouble();

        System.out.print("Enter value of b: ");
        double b = sc.nextDouble();

        System.out.print("Enter operation (add, subtract, multiply, divide): ");
        String op = sc.next();

        Calculator calc = new Calculator();

        try {
            double result = calc.calculate(a, b, op);
            System.out.println("Result: " + result);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}

