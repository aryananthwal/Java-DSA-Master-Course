// Problem - Petya and Strings(112A)
import java.util.Scanner;
public class P_112A_Petya_And_Strings {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		String a = sc.next();
		String b = sc.next();
		
		String a_new = a.toLowerCase();
		String b_new = b.toLowerCase();
		
		int count = 0;
		for(int i=0;i<a.length();i++) {
			if(a_new.charAt(i) > b_new.charAt(i)) {
				count = 1;
				break;
			}
			else if(b_new.charAt(i) > a_new.charAt(i)) {
				count = -1;
				break;
			}
		}
		System.out.println(count);
	}
}