// Problem - Word (59A)
import java.util.Scanner;
public class P_59_A_Word {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
		String upp = s.toUpperCase();
		String low = s.toLowerCase();
		int upperCount = 0;
		int lowerCount = 0;
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i) == upp.charAt(i)) {
				upperCount++;
			}
			else {
				lowerCount++;
			}
		}
		
		if(lowerCount >= upperCount) {
			System.out.println(low);
		}
		else {
			System.out.println(upp);
		}
	}
}