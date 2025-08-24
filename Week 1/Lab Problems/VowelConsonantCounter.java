import java.util.Scanner;

public class VowelConsonantCounter {

    // a. Method to check if a character is vowel or consonant
    public static String checkCharType(char ch) {
        // i. Convert to lowercase manually using ASCII values
        if (ch >= 'A' && ch <= 'Z') {
            ch = (char)(ch + 32); // Convert uppercase to lowercase
        }

        // ii. Check if alphabet
        if (ch >= 'a' && ch <= 'z') {
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                return "Vowel";
            } else {
                return "Consonant";
            }
        }
        return "Not a Letter";
    }

    // b. Method to count vowels and consonants in a string
    // Returns array [vowelCount, consonantCount]
    public static int[] countVowelsConsonants(String str) {
        int vowelCount = 0;
        int consonantCount = 0;

        for (int i = 0; ; i++) {
            try {
                char ch = str.charAt(i);
                String type = checkCharType(ch);
                if (type.equals("Vowel")) {
                    vowelCount++;
                } else if (type.equals("Consonant")) {
                    consonantCount++;
                }
            } catch (StringIndexOutOfBoundsException e) {
                break; // End of string
            }
        }
        return new int[] {vowelCount, consonantCount};
    }

    // c. Main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        int[] result = countVowelsConsonants(input);

        System.out.println("\nTotal Vowels: " + result[0]);
        System.out.println("Total Consonants: " + result[1]);
    }
}
