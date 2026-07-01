// Program 4 - Right Rotate Array
import java.util.Scanner;
public class P4_Right_Rotation {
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
		System.out.println();
		
		int last = a[n-1];
		for(int i=n-1;i>0;i--) {
			a[i] = a[i-1];
		}
		a[0] = last;
		
		System.out.println("Array after Right Rotation is: ");
		for(int i=0;i<n;i++) {
			System.out.print(a[i] + " ");
		}
	}
}