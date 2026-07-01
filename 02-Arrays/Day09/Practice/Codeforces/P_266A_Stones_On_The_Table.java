// Problem - Stones on the Table(266A)
import java.util.Scanner;
public class P_266A_Stones_On_The_Table {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		sc.nextLine();
		String s = sc.nextLine();
		
		int count = 0;
		for(int i=0;i<n-1;i++) {
			if(s.charAt(i) == s.charAt(i+1)) {
				count++;
			}
		}
		
		System.out.println(count);
	}
}