// Program 3 - Delete element at given position
import java.util.Scanner;
public class P3_Delete_Element {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the number of elements: ");
		int n = sc.nextInt();
		
		int a[] = new int[n+1];      // Used for shifting elements to the left
		for(int i=0;i<n;i++) {
			System.out.print("Enter element: ");
			a[i] = sc.nextInt();
		}
		
		System.out.print("Enter position to delete element: ");
		int position = sc.nextInt();
		
		for(int i=position;i<n;i++) {
			a[i] = a[i+1];
		}
		n--;
		
		System.out.print("Array after Deletion: ");
		for(int i=0;i<n;i++) {
			System.out.print(a[i] + " ");
		}
	}
}