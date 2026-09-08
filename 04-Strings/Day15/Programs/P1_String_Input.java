// Program 1 - Take name input and print it.
import java.util.Scanner;
public class P1_String_Input {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter name: ");
		String name = sc.nextLine();
		System.out.println(name);
	}
}