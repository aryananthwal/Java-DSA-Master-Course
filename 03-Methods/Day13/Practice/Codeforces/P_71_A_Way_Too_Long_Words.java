// Problem - Way Too Long Words (71A)
import java.util.Scanner;
public class P_71_A_Way_Too_Long_Words {
	static String abbreviatedString(String s) {
		if(s.length() > 10) {
			return s.charAt(0) + Integer.toString(s.length() - 2) + s.charAt(s.length() - 1);
		}
		return s;
	}
	
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		for(int i=0;i<n;i++) {
			String st = sc.next();
			System.out.println(abbreviatedString(st));
		}
	}
}