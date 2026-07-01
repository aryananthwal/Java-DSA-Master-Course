// Program 4 - Largest Element
import java.util.Scanner;
public class  P4_Largest_Element {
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
		
		int max = a[0];
		for(int i=0;i<n;i++) {
			if(a[i] > max){
				max = a[i];
			}
		}
		System.out.print("Largest element in array is: "+ max);
	}
}