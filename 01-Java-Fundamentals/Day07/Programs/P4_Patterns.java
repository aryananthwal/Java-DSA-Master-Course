// // Pattern 1
// // * 
// // **
// // ***
// // ****
// // *****
// public class P4_Patterns {
// 	public static void main(String args[]) {
		
// 		for(int i=1;i<=5;i++) {
// 			for(int j=1;j<=i;j++) {
// 				System.out.print("*");
// 			}
// 			System.out.println();
// 		}
// 	}
// }


// // Pattern 2 
// // *****
// // ****
// // ***
// // **
// // *
// public class P4_Patterns {
// 	public static void main(String args[]) {
		
// 		for(int i=5;i>=1;i--) {
// 			for(int j=1;j<=i;j++) {
// 				System.out.print("*");
// 			}
// 			System.out.println();
// 		}
// 	}
// }


// Pattern 3
// 1
// 12
// 123
// 1234
// 12345
public class P4_Patterns {
	public static void main(String args[]) {
		
		for(int i=1;i<=5;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(j);
			}
			System.out.println();
		}
	}
}