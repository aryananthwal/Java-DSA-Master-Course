// Problem - Beautiful Matrix(263A)
import java.util.Scanner;
public class P_263A_Beautiful_Matrix {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int a[][] = new int[5][5];
		for(int i=0;i<5;i++) {
			for(int j=0;j<=4;j++) {
				a[i][j] = sc.nextInt();
			}
		}
		int sum = 0;
		for(int i=0;i<5;i++) {
			for(int j=0;j<5;j++) {
				if(a[i][j] == 1) {
					sum = Math.abs(i-2) + Math.abs(j-2);
				}
			}
		}
		System.out.println(sum);
	}
}