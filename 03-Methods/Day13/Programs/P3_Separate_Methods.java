// Program 3 - Create:
// 	calculate(int a, int b)
// Print:
// 	Sum
// 	Difference
// 	Product
// by calling separate methods:
// 	add()
// 	subtract()
// 	multiply()
public class P3_Separate_Methods {
	static int add(int a, int b) {
		return a + b;
	}
	static int subtract(int a, int b) {
		return a - b;
	}
	static int multiply(int a, int b) {
		return a * b;
	}
	static void calculate(int c, int d) {
		System.out.println("Sum = " + add(c, d));
		System.out.println("Difference = " + subtract(c, d));
		System.out.println("Product = " + multiply(c, d));
	}
	public static void main(String args[]) {
		calculate(18, 10);
	}
}