// Program 1 - Factorial
// Input :
// 	5
// Output:
// 	120
import java.util.Scanner;
public class P1_Factorial {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the number: ");
		int n = sc.nextInt();
		
		int fact = 1;
		for(int i=1;i<=n;i++) {
			fact *= i;
		}
		System.out.print("Factorial number is: " + fact);
	}
}