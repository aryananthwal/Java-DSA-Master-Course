// Problem - Translation (41A)
import java.util.Scanner;
public class P_41_A_Translation {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		String s1 = sc.next();
		String s2 = sc.next();
		
		String rev = new StringBuilder(s1).reverse().toString();
		
		if(rev.equals(s2)) {
			System.out.println("YES");
		}
		else {
			System.out.println("NO");
		}
	}
}