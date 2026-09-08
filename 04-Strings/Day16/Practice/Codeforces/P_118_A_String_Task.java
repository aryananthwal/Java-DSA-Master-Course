// Problem - String Task (118A)
import java.util.Scanner;
public class P_118_A_String_Task {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
		s = s.toLowerCase();
		s = s.replaceAll("[aeiouy]", "");
		
//		String result = "";
//		for(int i=0;i<s.length();i++) {
//			result = result + '.' + s.charAt(i);
//		}
		
		// More Optimal Approach (Using StringBuilder
		StringBuilder result = new StringBuilder();
		for(int i=0;i<s.length();i++) {
			result.append('.').append(s.charAt(i));
		}
		
		System.out.println(result);
	}
}