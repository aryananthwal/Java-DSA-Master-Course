// Mini Calculator Project
// This is our 1st Mini Project.
// Menu:
// 	1. Addition
// 	2. Subtraction
//	3. Multiplication
//	4. Division
//	5. Modulus
import java.util.Scanner;
public class Calculator {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("1. Addition");
		System.out.println("2. Subtraction");
		System.out.println("3. Multiplication");
		System.out.println("4. Division");
		System.out.println("5. Modulus");
	
		System.out.print("Enter your choice: ");
		int choice = sc.nextInt();
	
		System.out.print("Enter first number: ");
		int a = sc.nextInt();
		System.out.print("Enter second number: ");
		int b = sc.nextInt();
	
		switch(choice) {
		case 1:
			System.out.println("Result = " + (a + b));
			break;
		case 2:
			System.out.println("Result = " + (a - b));
			break;
		case 3:
			System.out.println("Result = " + (a * b));
			break;
		case 4:
			System.out.println("Result = " + (a / b));
			break;
		case 5:
			System.out.println("Result = " + (a % b));
			break;
		default:
			System.out.println("Invalid Choice");
		}
	}
}
