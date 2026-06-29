// Program 3 - Print Multiplication table.
import java.util.Scanner;
public class P3_Repetition {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the number: ");
		int n = sc.nextInt();
		
		System.out.println("MULTIPLICATION TABLE");
		for(int i=1;i<=10;i++) {
			System.out.println(n + " x " + i + " = " + (n*i));
		}
	}
}