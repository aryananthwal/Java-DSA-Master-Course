// Problem - Team (231A)
import java.util.Scanner;
public class P_231_A_Team {
	static int add(int a, int b, int c) {
		return a + b + c;
	}
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int count = 0;
		for(int i=0;i<n;i++) {
			int petya = sc.nextInt();
			int vasya = sc.nextInt();
			int tonya = sc.nextInt();
			int result = add(petya, vasya, tonya);
			if(result >= 2) {
				count++;
			}
		}
		System.out.println(count);
	}
}