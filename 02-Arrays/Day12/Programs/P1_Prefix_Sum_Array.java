// Program 1 - Create Prefix Sum Array
import java.util.Scanner;
public class P1_Prefix_Sum_Array {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the number of elements in the array: ");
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
		System.out.println();
		
		int prefix[] = new int[n];
		prefix[0] = a[0];
		for(int i=1;i<n;i++) {
			prefix[i] = prefix[i-1] + a[i];
		}
		
		System.out.println("Prefix Sum Array is: ");
		for(int i=0;i<n;i++) {
			System.out.print(prefix[i] + " ");
		}
	}
}