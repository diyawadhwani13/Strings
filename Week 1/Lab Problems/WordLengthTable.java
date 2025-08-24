import java.util.Scanner;

public class WordLengthTable {

    // c. Method to find length of a string without using length()
    public static int findLength(String str) {
        int count = 0;
        try {
            while (true) {
                str.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {
            // reached end of string
        }
        return count;
    }

    // b. Method to split text into words without using split()
    public static String[] customSplit(String str) {
        int len = findLength(str);

        // Count words (considering spaces)
        int wordCount = 1;
        for (int i = 0; i < len; i++) {
            if (str.charAt(i) == ' ') {
                wordCount++;
            }
        }

        String[] words = new String[wordCount];
        int start = 0,
