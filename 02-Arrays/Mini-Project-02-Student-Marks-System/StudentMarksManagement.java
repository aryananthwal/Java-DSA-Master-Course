// STUDENT MARKS MANAGEMENT SYSTEM

// Features

// Using Arrays only

// Add Marks
// Display Marks
// Find Highest Marks
// Find Lowest Marks
// Calculate Average
// Linear Search Student
// Sort Marks (if you had studied sorting, otherwise don't include it yet)


// Concepts Used
// Arrays
// Loops
// Methods
// Scanner
// Searching

// Exactly matching our syllabus till Day 12.

import java.util.Arrays;
import java.util.Scanner;
public class StudentMarksManagement {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of students: ");
        int n = sc.nextInt();

        int a[] = new int[n];
        for(int i=0;i<n;i++){
            System.out.print("Enter marks for student: " + (i+1) + ": ");
            a[i] = sc.nextInt();
        }

        System.out.println("Marks of Students: ");
        for(int i=0;i<n;i++){
            System.out.print(a[i] + " ");
        }
        System.out.println();

        int highest = a[0];
        for(int i=1;i<n;i++){
            if(a[i] > highest){
                highest = a[i];
            }
        }
        System.out.println("Highest Marks: " + highest);

        int lowest = a[0];
        for(int i=1;i<n;i++){
            if(a[i] < lowest){
                lowest = a[i];
            }
        }
        System.out.println("Lowest Marks: " + lowest);

        int sum = 0;
        for(int i=0;i<n;i++){
            sum += a[i];
        }

        double average = sum / n;
        System.out.println("Average Marks: " + average);

        System.out.print("Enter marks to search: ");
        int target = sc.nextInt();
        
        boolean found = false;
        for(int i=0;i<n;i++){
            if(a[i] == target){
                System.out.println("Marks found at index: " + i);
                found = true;
                break;
            }
        }
        if(!found){
            System.out.println("Marks not found");
        }

        Arrays.sort(a);
        System.out.println("After Sorting: ");
        for(int i=0;i<n;i++){
            System.out.print(a[i] + " ");
        }
    }
}
