import java.util.Scanner;

public class StringLengthFinder {

    // Method to find length of a string without using length()
    public static int findLength(String str) {
        int count = 0;
        try {
            while (true) { // infinite loop
                str.charAt(count);  // will throw exception once index exceeds
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {
            // exception indicates we've gone past the last character
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // a. Take user input
        System.out.print("Enter a string: ");
        String input = sc.next();

        // b. Call user-defined method
        int customLength = findLength(input);

        // c. Compare with built-in length()
        System.out.println("Length using custom method: " + customLength);
        System.out.println("Length using built-in method: " + input.length());
    }
}
