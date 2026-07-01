// Features

// Input N numbers

// Find

// Largest
// Smallest
// Second Largest
// Second Smallest
// Average
// Sum
// Even Count
// Odd Count
// Prime Count
// Reverse Array

// Everything using arrays.


// Concepts Used

// - Arrays
// - Loops
// - Scanner Class
// - Linear Search
// - Array Traversal
// - Largest & Second Largest
// - Reverse Array
// - Conditional Statements


import java.util.Scanner;
public class NumberAnalyzer {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        int a[] = new int[n];
        for(int i=0;i<n;i++){
            System.out.print("Enter element: ");
            a[i] = sc.nextInt();
        }

        int largest = a[0];
        for(int i=1;i<n;i++){
            if(a[i] > largest){
                largest = a[i];
            }
        }
        System.out.println("Largest Element: " + largest);

        int smallest = a[0];
        for(int i=0;i<n;i++){
            if(a[i] < smallest){
                smallest = a[i];
            }
        }
        System.out.println("Smallest Element: " + smallest);

        int Largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(a[i] > Largest){
                secondLargest = Largest;
                Largest = a[i];
            }
            else if(a[i] > secondLargest && a[i] != Largest){
                secondLargest = a[i];
            }
        }
        System.out.println("Second Largest Element: " + secondLargest);

        int Smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            if(a[i] < Smallest){
                secondSmallest = Smallest;
                Smallest = a[i];
            } 
            else if(a[i] < secondSmallest && a[i] != Smallest){
                secondSmallest = a[i];
            }
        }
        System.out.println("Second Smallest Element: " + secondSmallest);

        int sum = 0;
        for(int i=0;i<n;i++){
            sum += a[i];
        }
        System.out.println("Sum of Elements: " + sum);

        double average = (double) sum/n;
        System.out.println("Average of Elements: " + average);

        int evenCount = 0;
        int oddCount = 0;
        for(int i=0;i<n;i++){
            if(a[i] % 2 == 0){
                evenCount++;
            }
            else{
                oddCount++;
            }
        }
        System.out.println("Even Count: " + evenCount);
        System.out.println("Odd Count: " + oddCount);

        int primeCount = 0;
        for(int i=0;i<n;i++){
            boolean isPrime = true;
            if(a[i] <= 1){
                isPrime = false;
            }
            else{
                for(int j=2;j<a[i];j++){
                    if(a[i] % j == 0){
                        isPrime = false;
                        break;
                    }
                }
            }
            if(isPrime){
                primeCount++;
            }
        }
        System.out.println("Prime Count: " + primeCount);

        int start = 0;
        int end = n-1;
        while(start < end){
            int temp = a[start];
            a[start] = a[end];
            a[end] = temp;

            start ++;
            end--;
        }
        System.out.println("Array after reversal: ");
        for(int i=0;i<n;i++){
            System.out.print(a[i] + " ");
        }
    }    
}
