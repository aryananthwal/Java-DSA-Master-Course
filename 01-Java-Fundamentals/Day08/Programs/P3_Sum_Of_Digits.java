// Program 3 - Sum of digits
// Input:
// 	1234
// Output:
// 	10
import java.util.Scanner;
public class P3_Sum_Of_Digits {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the number: ");
		int n = sc.nextInt();
		
		int sum = 0;
		while(n > 0) {
			int digit = n % 10;
			sum += digit;
			n /= 10;
		}
		System.out.println("Sum of digits is: " + sum);
	}
}