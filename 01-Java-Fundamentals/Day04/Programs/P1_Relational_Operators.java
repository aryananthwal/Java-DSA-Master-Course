// Program 1 - Realtional Operators
// 	Print:
//		true
//	if (age >= 18)
import java.util.Scanner;
public class P1_Relational_Operators {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Age: ");
		int age = sc.nextInt();
		
		System.out.println(age >= 18);
	}
}