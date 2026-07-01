// Program 2 - Frequency Count
// Input:
// 	1 2 3 2 4 2 5
// Target :
//	2
// Output:
// 	3
import java.util.Scanner;
public class P2_Frequency_Count {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the number of element: ");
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
		
		System.out.print("Enter the number to count: ");
		int num = sc.nextInt();
		
		int freqCount = 0;
		for(int i=0;i<n;i++) {
			if(a[i] == num) {
				freqCount++;
			}
		}
		
		System.out.print("Frequency of number in array is: " + freqCount);	
	}
}