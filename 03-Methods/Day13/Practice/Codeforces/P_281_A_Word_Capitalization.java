// Problem - Word Capitalization (281A)
import java.util.Scanner;
public class P_281_A_Word_Capitalization {
	static String capitalLetter(String s) {
		return s.toUpperCase();
	}
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		String word = sc.next();
		String new_word = capitalLetter(word);
		String output = word.replaceFirst(String.valueOf(word.charAt(0)), String.valueOf(new_word.charAt(0)));
		System.out.println(output);	
	}
}