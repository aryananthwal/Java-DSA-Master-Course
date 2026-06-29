// Challenge 2 - Strong Number
// Example: 
// 	145
// Bacause:
// 	1! + 4! + 5! = 145
import java.util.Scanner;
public class C2_Strong_Number {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the number: ");
		int n = sc.nextInt();
		int num = n;
		
		int sum = 0;
		while(n > 0) {
			int digit = n % 10;
			int fact = 1;
			for(int i=1;i<=digit;i++) {
				fact *= i;
			}
			sum += fact;
			n /= 10;
		}
		
		if(sum == num) {
			System.out.println("Strong Number");
		}
		else {
			System.out.println("Not a Strong Number");
		}
	}
}