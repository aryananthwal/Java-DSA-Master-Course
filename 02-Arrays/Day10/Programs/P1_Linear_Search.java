// Program 1 - Linear Search
// Input:
// 	10 20 30 40 50
// Target:
// 	40
// Output:
// 	Found at Index 3
import java.util.Scanner;
public class P1_Linear_Search {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the number of elements: ");
		int n = sc.nextInt();
		
		int a[] = new int[n];
		for(int i=0;i<n;i++) {
			System.out.print("Enter element: ");
			a[i] = sc.nextInt();
		}
		
		System.out.print("Array Elements: ");
		for(int i=0;i<n;i++) {
			System.out.print(a[i] + " ");
		}
		System.out.println();
		
		System.out.print("Enter target element: ");
		int target = sc.nextInt();
		int index = -1;
		boolean found = false;
		for(int i=0;i<n;i++) {
			if(a[i] == target) {
				found = true;
				index = i;
				break;
			}
		}
		
		if(found) {
			System.out.print("Element is found at index: " + index);
		}
		else {
			System.out.println("Element does not exist in the array.");
		}
	}
}