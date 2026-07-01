// Program 2 - Range Sum Query
// Input:
// 	10 20 30 40 50
// Query:
// 	1 	3
// Output:
// 	90
import java.util.Scanner;
public class P2_Range_Sum_Query {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the number of elements: ");
		int n = sc.nextInt();
		
		int a[] = new int[n];
		for(int i=0;i<n;i++) {
			System.out.print("Enter element: ");
			a[i] = sc.nextInt();
		}
		
		System.out.println("Array elements: ");
		for(int i=0;i<n;i++) {
			System.out.print(a[i] + " ");
		}
		System.out.println();
		
		System.out.print("Enter left: ");
		int l = sc.nextInt();
		System.out.print("Enter right: ");
		int r = sc.nextInt();
		
		int prefixSum[] = new int[n];
		prefixSum[0] = a[0];
		for(int i=1;i<n;i++) {
			prefixSum[i] = prefixSum[i-1] + a[i];
		}
		
		int rangeSum = prefixSum[r] - prefixSum[l-1];
		System.out.print("Sum between the range " + l + " and " + r + " is: " + rangeSum);
	}
}