// Challenge 1 - Palindrome Number
// Input:
// 	121
// Output:
// 	Palindrome
// Hint:
// Reverse the number and compare.
import java.util.Scanner;
public class C1_Palindrome_Number {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the number: ");
		int n = sc.nextInt();
		int num = n;
		
		int reverse = 0;
		while(n > 0) {
			int digit = n % 10;
			reverse = reverse * 10 + digit;
			n /= 10;
		}
		if(num == reverse) {
			System.out.println("Palindrome");
		}
		else {
			System.out.println("Not a palindrome");
		}
	}
}