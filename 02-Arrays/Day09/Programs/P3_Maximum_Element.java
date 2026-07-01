// Program 3 - Find Maximum Element
// Input:
// 	10 70 30 90 20
// Output:
// 	90
import java.util.Scanner;
public class P3_Maximum_Element {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter no. of elements: ");
		int n = sc.nextInt();
		
		int a[] = new int[n];
		for(int i=0;i<n;i++) {
			System.out.print("Enter element: ");
			a[i] = sc.nextInt();
		}
		
		int max = a[0];
		for(int i=1;i<a.length;i++) {
			if(a[i] > max) {
				max = a[i];
			}
		}
		System.out.print("Maximum Element is: " + max);
	}
}