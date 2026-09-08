import java.util.Scanner;

public class StringToolkit {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println("       STRING TOOLKIT");
        System.out.println("=================================");

        System.out.print("Enter a String: ");
        String str = sc.nextLine();

        int choice;

        do {

            System.out.println("\n----------- MENU -----------");
            System.out.println("1. String Length");
            System.out.println("2. Convert to Uppercase");
            System.out.println("3. Convert to Lowercase");
            System.out.println("4. Reverse String");
            System.out.println("5. Check Palindrome");
            System.out.println("6. Count Vowels");
            System.out.println("7. Count Consonants");
            System.out.println("8. Count Words");
            System.out.println("9. Remove Extra Spaces");
            System.out.println("10. Replace Character");
            System.out.println("11. Extract Substring");
            System.out.println("12. Exit");
            System.out.println("-----------------------------");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("Length: " + str.length());
                    break;

                case 2:
                    System.out.println("Uppercase: " + str.toUpperCase());
                    break;

                case 3:
                    System.out.println("Lowercase: " + str.toLowerCase());
                    break;

                case 4:
                    StringBuilder reversed = new StringBuilder(str);
                    reversed.reverse();

                    System.out.println("Reversed String: " + reversed);
                    break;

                case 5:
                    StringBuilder palindromeBuilder = new StringBuilder(str);
                    String reversedString = palindromeBuilder.reverse().toString();

                    if (str.equalsIgnoreCase(reversedString)) {
                        System.out.println("The String is a Palindrome.");
                    } else {
                        System.out.println("The String is not a Palindrome.");
                    }
                    break;

                case 6:
                    int vowels = 0;

                    for (int i = 0; i < str.length(); i++) {

                        char ch = Character.toLowerCase(str.charAt(i));

                        if (ch == 'a' || ch == 'e' || ch == 'i'
                                || ch == 'o' || ch == 'u') {
                            vowels++;
                        }
                    }

                    System.out.println("Vowels: " + vowels);
                    break;

                case 7:
                    int consonants = 0;

                    for (int i = 0; i < str.length(); i++) {

                        char ch = Character.toLowerCase(str.charAt(i));

                        if (Character.isLetter(ch)
                                && ch != 'a'
                                && ch != 'e'
                                && ch != 'i'
                                && ch != 'o'
                                && ch != 'u') {

                            consonants++;
                        }
                    }

                    System.out.println("Consonants: " + consonants);
                    break;

                case 8:
                    String trimmed = str.trim();

                    if (trimmed.isEmpty()) {
                        System.out.println("Word Count: 0");
                    } else {
                        String[] words = trimmed.split("\\s+");
                        System.out.println("Word Count: " + words.length);
                    }
                    break;

                case 9:
                    String cleaned = str.trim().replaceAll("\\s+", " ");
                    System.out.println("Updated String: " + cleaned);
                    break;

                case 10:
                    System.out.print("Enter character to replace: ");
                    char oldChar = sc.nextLine().charAt(0);

                    System.out.print("Enter replacement character: ");
                    char newChar = sc.nextLine().charAt(0);

                    System.out.println("Updated String: "
                            + str.replace(oldChar, newChar));
                    break;

                case 11:
                    System.out.print("Enter starting index: ");
                    int start = sc.nextInt();

                    System.out.print("Enter ending index: ");
                    int end = sc.nextInt();

                    if (start >= 0 && end <= str.length() && start <= end) {
                        System.out.println("Substring: "
                                + str.substring(start, end));
                    } else {
                        System.out.println("Invalid indexes.");
                    }
                    break;

                case 12:
                    System.out.println("Exiting String Toolkit...");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 12);

        sc.close();
    }
}