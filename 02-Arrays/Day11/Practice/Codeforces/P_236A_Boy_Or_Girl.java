import java.util.Arrays;
// Problem - Boy or Girl(236A)
import java.util.Scanner;
public class P_236A_Boy_Or_Girl {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		String s = sc.next();
		char[] characters = s.toCharArray();
		Arrays.sort(characters);
		
		int count = 0;
		for(int i=0;i<characters.length;i++) {
			if(i == 0 || characters[i] != characters[i-1]) {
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