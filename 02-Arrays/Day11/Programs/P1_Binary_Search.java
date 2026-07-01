// Program 1 - Binary Search
// Input:
// 	10 20 30 40 50
// Target :
// 	40
// Output:
// 	3
import java.util.Scanner;
public class P1_Binary_Search {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the number of elements: ");
		int n = sc.nextInt();
		
		int a[] = new int[n];
		for(int i=0;i<n;i++) {
			System.out.print("Enter element: ");
			a[i] = sc.nextInt();
		}
		
		System.out.print("Enter target element: ");
		int target = sc.nextInt();
		
		int low = 0;
		int high = n-1;
		int index = -1;
		while(low <= high) {
			int mid = (low + high) / 2;
			if(a[mid] == target) {
				index = mid;
				break;
			}
			else if(target > a[mid]) {
				low = mid + 1;
			}
			else {
				high = mid - 1;
			}
		}
		System.out.println("Element " + target + " is found at index: " + index);
	}
}