// Program 3 - Pass By Value demonstration.
// Show that original variable remains unchanged.
// public class P2_Pass_By_Value {
// 	static void show(int x) {
// 		x = 100;
// 	}
// 	public static void main(String args[]) {
// 		int num = 10;
// 		show(num);    // The value of num will still be 10 
// 		System.out.println(num);
// 	}
// }

public class P2_Pass_By_Value {
	static int show(int x) {
		x = 100;
		return x;
	}
	public static void main(String args[]) {
		int num = 10;
		show(num);
		System.out.println(num);
		System.out.println(show(num));   // This will print num as 100.
	}
}