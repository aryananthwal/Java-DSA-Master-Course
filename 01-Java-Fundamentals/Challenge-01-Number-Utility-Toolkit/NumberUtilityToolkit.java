//  Features

// - Check Even or Odd
// - Check Prime Number
// - Find Factorial
// - Reverse a Number
// - Check Palindrome Number
// - Sum of Digits
// - Count Digits
// - Generate Multiplication Table
// - Print Number Patterns
// - Exit Program


//  Concepts Used

// - Variables
// - Data Types
// - Scanner Class
// - Arithmetic Operators
// - Relational Operators
// - Logical Operators
// - if-else
// - switch-case
// - for Loop
// - while Loop
// - do-while Loop
// - break
// - continue


import java.util.Scanner;
public class NumberUtilityToolkit {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Number Utility Toolkit");
        System.out.println("1. Check Even or Odd");
        System.out.println("2. Check Prime Number");
        System.out.println("3. Find Factorial");
        System.out.println("4. Reverse a Number");
        System.out.println("5. Check Palindrome Number");
        System.out.println("6. Sum of Digits");
        System.out.println("7. Count Digits");
        System.out.println("8. Generate Multiplication Table");
        System.out.println("9. Print Number Patterns");
        System.out.println("10. Exit Program");
        int choice;
        do{
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch(choice){
                case 1:
                    System.out.println("Enter the number: ");
                    int n1 = sc.nextInt();
                    if(n1 % 2 == 0){
                        System.out.println("Even Number");
                    }
                    else{
                        System.out.println("Odd Number");
                    }
                    break;

                case 2:
                    System.out.println("Enter the number: ");
                    int n2 = sc.nextInt();
                    boolean isPrime = true;
                    if(n2 <= 1){
                        isPrime = false;
                    }
                    else{
                        for(int i=2;i<n2;i++){
                            if(n2 % i == 0){
                                isPrime = false;
                                break;
                            }
                        }
                    }
                    if(isPrime){
                        System.out.println("Prime Number");
                    }
                    else{
                        System.out.println("Not a Prime Number");
                    }
                    break;

                case 3:
                    System.out.println("Enter the number: ");
                    int n3 = sc.nextInt();
                    int fact = 1;
                    for(int i=1;i<=n3;i++){
                        fact *= i;
                    }
                    System.out.println("Factorial of " + n3 + " is: " + fact);
                    break;

                case 4:
                    System.out.println("Enter the number: ");
                    int n4 = sc.nextInt();
                    int rev = 0;
                    while(n4 > 0){
                        int digit = n4 % 10;
                        rev = rev * 10 + digit;
                        n4 /= 10;
                    }
                    System.out.println("Reversed Number is: " + rev);
                    break;

                case 5:
                    System.out.println("Enter the number: ");
                    int n5 = sc.nextInt();
                    int original = n5;
                    int reverse = 0;
                    while(n5 > 0){
                        int digit = n5 % 10;
                        reverse = reverse * 10 + digit;
                        n5 /= 10;
                    }
                    if(original == reverse){
                        System.out.println("Palindrome Number");
                    }
                    else{
                        System.out.println("Not a Palindrome Number");
                    }
                    break;

                case 6:
                    System.out.println("Enter the number: ");
                    int n6 = sc.nextInt();
                    int sum = 0;
                    while(n6 > 0){
                        int digit = n6 % 10;
                        sum += digit;
                        n6 /= 10;
                    }
                    System.out.println("Sum of Digits is: " + sum);
                    break;

                case 7:
                    System.out.println("Enter the number: ");
                    int n7 = sc.nextInt();
                    int count = 0;
                    while(n7 > 0){
                        count++;
                        n7 /= 10;
                    }
                    System.out.println("Number of Digits is: " + count);
                    break;
                
                case 8:
                    System.out.println("Enter the number: ");
                    int n8 = sc.nextInt();
                    System.out.println("Multiplication Table of " + n8 + ":");
                    for(int i=1;i<=10;i++){
                        System.out.println(n8 + " x " + i + " = " + (n8 * i));
                    }
                    break;

                case 9:
                    System.out.println("Enter the number of rows: ");
                    int rows = sc.nextInt();
                    for(int i=1;i<=rows;i++){
                        for(int j=1;j<=i;j++){
                            System.out.print("* ");
                        }
                        System.out.println();
                    }
                    break;
                
                case 10:
                    System.out.println("Exiting Program...");
                    break;

                default:
                    System.out.println("Invalid Choice");
                    break;
            } 
        } while(choice != 10);
    }
}
