// Program 4 - Find Minimum Element
import java.util.Scanner;
public class P4_Minimum_Element {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter no. of elements: ");
		int n = sc.nextInt();
		
		int a[] = new int[n];
		for(int i=0;i<n;i++) {
			a[i] = sc.nextInt();
		}
		int min = a[0];
		for(int i=1;i<a.length;i++) {
			if(a[i] < min) {
				min = a[i];
			}
		}
		System.out.print("Minimum Element is: " + min);
	}
}