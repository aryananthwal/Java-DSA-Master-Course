// Problem - Word(59A)
import java.util.Scanner;
public class P_59A_Word {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
//		String s = sc.next();
//		String upp = s.toUpperCase();
//		String low = s.toLowerCase();
//		
//		char[] letters = s.toCharArray();
//		char[] upperLetters = upp.toCharArray();
//		char[] lowerLetters = low.toCharArray();
//		
//		int upperCount = 0;
//		int lowerCount = 0;
//		for(int i=0;i<letters.length;i++) {
//			if(letters[i] == upperLetters[i]) {
//				upperCount++;
//			}
//			else {
//				lowerCount++;
//			}
//		}
//		
//		if(lowerCount >= upperCount) {
//			System.out.print(low);
//		}
//		else {
//			System.out.print(upp);
//		}
		
		
		// Another Way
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
			System.out.print(low);
		}
		else {
			System.out.print(upp);
		}
	}
}