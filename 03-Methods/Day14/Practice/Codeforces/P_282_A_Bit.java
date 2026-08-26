// Problem - Bit++ (282A)
import java.util.Scanner;
public class P_282_A_Bit {
	static int increment(int x) {
		return x + 1;
	}
	static int decrement(int x) {
		return x - 1;
	}
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int result = 0;
		for(int i=0;i<n;i++) {
			String s = sc.next();
			if(s.equals("++X") || s.equals("X++")) {
				result = increment(result);
			}
			else {
				result = decrement(result);
			}
		}
		System.out.println(result);
	}
}