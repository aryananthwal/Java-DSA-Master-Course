// Program 3 - Left Rotate Array
import java.util.Scanner;
public class P3_Left_Rotation {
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
		
		int first = a[0];
		for(int i=0;i<n-1;i++) {
			a[i] = a[i+1];
		}
		a[n-1] = first;
		
		System.out.println("Array after Left Rotation is: ");
		for(int i=0;i<n;i++) {
			System.out.print(a[i] + " ");
		}
	}
}