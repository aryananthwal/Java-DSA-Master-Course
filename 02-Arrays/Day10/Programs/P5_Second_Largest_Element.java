// Program 5 - Second Largest Element
import java.util.Scanner;
public class P5_Second_Largest_Element {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the number of elements: ");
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
		
		int largest = Integer.MIN_VALUE;
		int secondLargest = Integer.MIN_VALUE;
		
		for(int i=0;i<n;i++) {
			if(a[i] > largest) {
				secondLargest = largest;
				largest = a[i];
			}
			else if(a[i] > secondLargest && a[i] != largest) {
				secondLargest = a[i];
			}
		}
		System.out.print("Second Largest Element in the Array is: " + secondLargest);
	}
}