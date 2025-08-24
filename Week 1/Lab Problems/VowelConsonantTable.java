import java.util.Scanner;

public class VowelConsonantTable {

    // a. Method to check if a character is vowel, consonant, or not a letter
    public static String checkCharType(char ch) {
        // i. Convert to lowercase manually using ASCII values
        if (ch >= 'A' && ch <= 'Z') {
            ch = (char)(ch + 32); // convert uppercase to lowercase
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

    // b. Method to find vowels and consonants in a string and return 2D array
    public static String[][] analyzeString(String str) {
        int len = 0;
        try {
            while (true) {  // find length without using length()
                str.charAt(len);
                len++;
            }
        } catch (StringIndexOutOfBoundsException e) {
            // done
        }

        String[][] result = new String[len][2];

        for (int i = 0; i < len; i++) {
            char ch = str.charAt(i);
            result[i][0] = String.valueOf(ch);      // store character
            result[i][1] = checkCharType(ch);       // store type
        }

        return result;
    }

    // c. Method to display 2D Array in tabular format
    public static void displayTable(String[][] table) {
        System.out.println("\nCharacter\tType");
        System.out.println("-----------------------------");
        for (int i = 0; i < table.length; i++) {
            System.out.println(table[i][0] + "\t\t" + table[i][1]);
        }
    }

    // d. Main function
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        String[][] analysis = analyzeString(input);

        displayTable(analysis);
    }
}
