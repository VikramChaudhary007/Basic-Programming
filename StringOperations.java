import java.util.Scanner;

public class StringOperations {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Take string input
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        // Reverse String
        String reverse = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            reverse = reverse + str.charAt(i);
        }

        // Count Vowels
        int vowelCount = 0;
        for (int i = 0; i < str.length(); i++) {
            char ch = Character.toLowerCase(str.charAt(i));

            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                vowelCount++;
            }
        }

        // Print Results
        System.out.println("Reverse String: " + reverse);
        System.out.println("Number of Vowels: " + vowelCount);
        System.out.println("String Length: " + str.length());

        sc.close();
    }
}