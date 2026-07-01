// Program 3 - Reverse Array
// Input:
// 	10 20 30 40 50
// Output: 
// 	50 40 30 20 10
import java.util.Scanner;
public class P3_Reverse_Array {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter number of elements: ");
		int n = sc.nextInt();
		
		int a[] = new int[n];
		for(int i=0;i<n;i++) {
			System.out.print("Enter element: ");
			a[i] = sc.nextInt();
		}
		System.out.println("Array Elements: ");
		for(int i=0;i<n;i++) {
			System.out.print(a[i] + " ");
		}
		
		int start = 0;
		int end = n-1;
		
		while(start < end) {
			int temp = a[start];
			a[start] = a[end];
			a[end] = temp;
			
			start++;
			end--;
		}
		System.out.println();
		
		System.out.println("Array after reversal: ");
		for(int i=0;i<n;i++) {
			System.out.print(a[i] + " ");
		}
	}
}