import java.util.Arrays;
// Problem - Helpful Maths(339A)
import java.util.Scanner;
public class P_339A_Helpful_Maths {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		String s = sc.next();
		
		String original = s.replace("+", "");
		
		char numbers[] = original.toCharArray();

		Arrays.sort(numbers);
		
		for(int i=0;i<numbers.length;i++) {
			System.out.print(numbers[i]);
			
			if(i < numbers.length-1) {
				System.out.print("+");
			}
		}
	}
}