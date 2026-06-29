// Example 2 - Simple Menu
import java.util.Scanner;
public class P2_Menu_Driven {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("1. Java");
		System.out.println("2. Python");
		System.out.println("3. C++");
		
		System.out.print("Enter your language: ");
		int choice = sc.nextInt();
		
		switch(choice) {
		case 1:
			System.out.println("Java Selected");
			break;
		case 2:
			System.out.println("Python Selected");
			break;
		case 3:
			System.out.println("C++ Selected");
			break;
		default:
			System.out.println("Invalid Choice");
		}
	}
}