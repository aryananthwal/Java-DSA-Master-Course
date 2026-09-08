// Program 1 - Character Frequency
// Count frequency of:
// 	a
// in:
//	banana
import java.util.Scanner;
public class P1_Character_Frequency {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
		char ch = 'a';
		int count = 0;
		for(int i=0;i<s.length();i++) {
			if(ch == s.charAt(i)) {
				count++;
			}
		}
		System.out.println(count);
	}
}