import java.util.Arrays;

// Problem - Beautiful Year(271A)
import java.util.Scanner;
public class P_271A_Beautiful_Year {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		while(true) {
			n++;
			String year = Integer.toString(n);
			char a = year.charAt(0);
			char b = year.charAt(1);
			char c = year.charAt(2);
			char d = year.charAt(3);
			
			if(a != b && a != c && a != d && b != c && b != d && c != d) {
				System.out.println(year);
				break;
			}
		}
	}
}