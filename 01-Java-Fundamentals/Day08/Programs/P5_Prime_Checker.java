// Prime checker
// Input:
// 	17
// Output:
//	Prime
import java.util.Scanner;
public class P5_Prime_Checker {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the number: ");
		int n = sc.nextInt();
		
		boolean isPrime = true;
		for(int i=2;i<n;i++) {
			if(n % i == 0) {
				isPrime = false;
			}
		}
		
		if(isPrime) {
			System.out.println("Prime");
		}
		else {
			System.out.println("Not Prime");
		}
	}
}