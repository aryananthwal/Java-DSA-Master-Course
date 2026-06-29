// Program 4 - Reverse number
// Input:
// 	1234
// Output:
// 	4321
import java.util.Scanner;
public class P4_Reverse_Number {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the number: ");
		int n = sc.nextInt();
		
		int reverse = 0;
		while(n > 0) {
			int digit = n % 10;
			reverse = reverse * 10 + digit;
			n /= 10;
		}
		System.out.println("Reversal of number is: " + reverse);
	}
}
