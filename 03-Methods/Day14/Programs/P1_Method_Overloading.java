// Program 1 - Method Overloading
// Create:
// 	show(int a)
// 	show(double a)
//  show(String a)
public class P1_Method_Overloading {
	static void show(int a) {
		System.out.println(a);
	}
	static void show(double a) {
		System.out.println(a);
	}
	static void show(String a) {
		System.out.println(a);
	}
	public static void main(String args[]) {
		show(18);
		show(18.18);
		show("Aryan Anthwal");
	}
}