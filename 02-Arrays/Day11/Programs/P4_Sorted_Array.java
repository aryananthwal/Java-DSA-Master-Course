// Program 4 - Check whether an array is sorted
// Example:
// 	10 20 30 40
// Output:
// 	Sorted
import java.util.Scanner;
public class P4_Sorted_Array {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the number of elements: ");
		int n = sc.nextInt();
		
		int a[] = new int[n];
		for(int i=0;i<n;i++) {
			System.out.print("Enter element: ");
			a[i] = sc.nextInt();
		}
		
		boolean sorted = true;
		for(int i=0;i<n-1;i++) {
			if(a[i] > a[i+1]) {
				sorted = false;
				break;
			}
		}
		if(sorted) {
			System.out.println("Sorted");
		}
		else {
			System.out.println("Not Sorted");
		}
	}
}