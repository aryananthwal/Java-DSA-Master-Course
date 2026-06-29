// Program 2 - Count Digits
// Input:
// 	12345
// Output:
// 	5
import java.util.Scanner;
public class P2_Count_Digits {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the number: ");
		int n = sc.nextInt();
		
		int count = 0;
		while(n > 0) {
			int digits = n / 10;
			count ++;
			n /= 10;
		}
		System.out.println("Number of digits is: " + count);
	}
}