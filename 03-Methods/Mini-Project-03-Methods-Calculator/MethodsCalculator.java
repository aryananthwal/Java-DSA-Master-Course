import java.util.Scanner;

public class MethodsCalculator {

    // Addition
    static double add(double a, double b) {
        return a + b;
    }

    // Subtraction
    static double subtract(double a, double b) {
        return a - b;
    }

    // Multiplication
    static double multiply(double a, double b) {
        return a * b;
    }

    // Division
    static double divide(double a, double b) {
        return a / b;
    }

    // Modulus
    static double modulus(double a, double b) {
        return a % b;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== METHODS CALCULATOR =====");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Modulus");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if (choice >= 1 && choice <= 5) {

                System.out.print("Enter first number: ");
                double num1 = sc.nextDouble();

                System.out.print("Enter second number: ");
                double num2 = sc.nextDouble();

                switch (choice) {

                    case 1:
                        System.out.println("Result = " + add(num1, num2));
                        break;

                    case 2:
                        System.out.println("Result = " + subtract(num1, num2));
                        break;

                    case 3:
                        System.out.println("Result = " + multiply(num1, num2));
                        break;

                    case 4:
                        if (num2 == 0) {
                            System.out.println("Cannot divide by zero.");
                        } else {
                            System.out.println("Result = " + divide(num1, num2));
                        }
                        break;

                    case 5:
                        if (num2 == 0) {
                            System.out.println("Cannot perform modulus by zero.");
                        } else {
                            System.out.println("Result = " + modulus(num1, num2));
                        }
                        break;
                }

            } else if (choice == 6) {

                System.out.println("Calculator closed.");

            } else {

                System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}