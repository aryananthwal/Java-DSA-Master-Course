// Program 2 - Toggle Case
// Input:
// 	JaVa
// Output:
// 	jAvA
import java.util.Scanner;
public class P2_Toggle_Case {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
		String toggle = "";
		for(int i=0;i<s.length();i++) {
			char ch = s.charAt(i);
			if(Character.isLowerCase(ch)) {
				toggle += Character.toUpperCase(ch);
			}
			else {
				toggle += Character.toLowerCase(ch);
			}
		}
		System.out.println("Toggle Case = " + toggle);
	}
}