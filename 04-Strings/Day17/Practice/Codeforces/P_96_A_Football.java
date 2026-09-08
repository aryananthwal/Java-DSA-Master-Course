// Problem - Football (96 A)
import java.util.Scanner;
public class P_96_A_Football {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
//		boolean danger = false;
//		int count = 1;
//		for(int i=0;i<s.length()-1;i++) {
//			if(s.charAt(i) == s.charAt(i+1)) {
//				count++;
//			}
//			else {
//				count = 1;
//			}
//			if(count == 7) {
//				danger = true;
//				break;
//			}
//		}
//		if(danger) {
//			System.out.println("YES");
//		}
//		else {
//			System.out.println("NO");
//		}
		
		// Optimal 
		if(s.contains("0000000") || s.contains("1111111")) {
			System.out.println("YES");
		}
		else {
			System.out.println("NO");
		}
	}
}