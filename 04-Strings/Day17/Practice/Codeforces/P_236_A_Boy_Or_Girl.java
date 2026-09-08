import java.util.Arrays;
// Problem - Boy or Girl (236A)
import java.util.Scanner;
public class P_236_A_Boy_Or_Girl {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
		char letters[] = s.toCharArray();
		int count = 1;
		Arrays.sort(letters);
		if(s.length() == 0) {
			count = 0;
		}
		for(int i=0;i<s.length()-1;i++) {
			if(letters[i] != letters[i+1]) {
				count++;
			}
		}
		if(count % 2 == 0) {
			System.out.println("CHAT WITH HER!");
		}
		else {
			System.out.println("IGNORE HIM!");
		}
	}
}