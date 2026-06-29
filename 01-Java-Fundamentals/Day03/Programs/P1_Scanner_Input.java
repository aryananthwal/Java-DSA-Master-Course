// First Input Program
import java.util.Scanner;

public class P1_Scanner_Input {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Age: ");
		int age = sc.nextInt();
		System.out.println("Age: " + age);
	}
}