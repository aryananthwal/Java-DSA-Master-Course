// Program 5 - Check Palindrome String.

public class P3_Palindrome_String {
	public static void main(String args[]) {
//		// Method 1 - Do reverse and check both strings
//		String s = "Madam";
//		String rev = "";
//		for(int i=s.length()-1;i>=0;i--) {
//			rev += s.charAt(i);
//		}
//		if(rev.equalsIgnoreCase(s)) {
//			System.out.println("Palindrome");
//		}
//		else {
//			System.out.println("Not Palindrome");
//		}
		
		// Method 2 - Two Pointers
		String s = "Level";
		String upp = s.toUpperCase();
		int start = 0;
		int end = s.length()-1;
		boolean palindrome = true;
		while(start < end) {
			if(upp.charAt(start) != upp.charAt(end)) {
				palindrome = false;
				break;
			}
			start++;
			end--;
		}
		if(palindrome) {
			System.out.println("Palindrome");
		}
		else {
			System.out.println("Not Palindrome");
		}
	}
}