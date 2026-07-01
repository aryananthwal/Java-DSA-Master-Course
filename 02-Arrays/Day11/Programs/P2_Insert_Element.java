// Program 2 - Insert element at given position
import java.util.Scanner;
public class P2_Insert_Element {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the number of elements: ");
		int n = sc.nextInt();
		
		int a[] = new int[n+1];    // Used for inserting an extra element using right shift
		for(int i=0;i<n;i++) {
			System.out.print("Enter element: ");
			a[i] = sc.nextInt();
		}
		
		System.out.print("Enter position to insert element: ");
		int position = sc.nextInt();
		System.out.print("Enter the value to insert: ");
		int value = sc.nextInt();
		
		for(int i=n;i>position;i--) {
			a[i] = a[i-1];
		}
		a[position] = value;
		n++;
		
		System.out.println("Array after insertion is: ");
		for(int i=0;i<n;i++) {
			System.out.print(a[i] + " ");
		}
	}
}