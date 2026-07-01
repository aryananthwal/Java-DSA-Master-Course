// Program 2 - Sum of Array Elements
// Input:
// 	10 20 30 40 50
// Output:
// 	150
import java.util.Scanner;
public class P2_Sum_Of_Array_Elements {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter number of elements: ");
		int n = sc.nextInt();
		int arr[] = new int[n];
		int sum = 0;
		for(int i=0;i<n;i++) {
			System.out.print("Enter element: ");
			arr[i] = sc.nextInt();
		}
		
		for(int i=0;i<arr.length;i++) {
			sum += arr[i];
		}
		System.out.println(sum);
	}
}