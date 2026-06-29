// Challenge 3 - Print all Prime Numbers from 1 to N
// Input:
// 	50
// Output:
// 	2 3 5 7 11 ...
import java.util.Scanner;
public class C3_Prime_Numbers_Between_1_To_N {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the number: ");
		int n = sc.nextInt();
		
		for(int i=2;i<n;i++) {
			int count = 0;
			for(int j=2;j<i;j++) {
				if(i % j == 0) {
					count++;
				}
			}
			if(count == 0) {
				System.out.println(i);
			}
		}
		
	}
}