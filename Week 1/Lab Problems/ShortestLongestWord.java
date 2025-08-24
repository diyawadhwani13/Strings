import java.util.Scanner;

public class ShortestLongestWord {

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

        // Count words
        int wordCount = 1;
        for (int i = 0; i < len; i++) {
            if (str.charAt(i) == ' ') {
                wordCount++;
            }
        }

        String[] words = new String[wordCount];
        int start = 0, wordIndex = 0;

        for (int i = 0; i <= len; i++) {
            if (i == len || str.charAt(i) == ' ') {
                String word = "";
                for (int j = start; j < i; j++) {
                    word += str.charAt(j);
                }
                words[wordIndex++] = word;
                start = i + 1;
            }
        }
        return words;
    }

    // d. Method to create 2D array of word and its length
    public static String[][] createWordLengthTable(String[] words) {
        String[][] table = new String[words.length][2];

        for (int i = 0; i < words.length; i++) {
            int length = findLength(words[i]);
            table[i][0] = words[i];                  // word
            table[i][1] = String.valueOf(length);    // length as String
        }

        return table;
    }

    // e. Method to find shortest and longest word
    // Returns [shortestIndex, longestIndex]
    public static int[] findShortestAndLongest(String[][] table) {
        int shortestIndex = 0;
        int longestIndex = 0;

        for (int i = 1; i < table.length; i++) {
            int length = Integer.parseInt(table[i][1]);
            int shortestLength = Integer.parseInt(table[shortestIndex][1]);
            int longestLength = Integer.parseInt(table[longestIndex][1]);

            if (length < shortestLength) {
                shortestIndex = i;
            }
            if (length > longestLength) {
                longestIndex = i;
            }
        }

        return new int[] {shortestIndex, longestIndex};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // a. Take user input
        System.out.print("Enter a sentence: ");
        String input = sc.nextLine();

        // b. Split into words
        String[] words = customSplit(input);

        // d. Generate 2D table
        String[][] wordTable = createWordLengthTable(words);

        // e. Find shortest and longest
        int[] result = findShortestAndLongest(wordTable);

        // f. Display result
        System.out.println("\nWord\t\tLength");
        System.out.println("-------------------------");
        for (int i = 0; i < wordTable.length; i++) {
            System.out.println(wordTable[i][0] + "\t\t" + wordTable[i][1]);
        }

        System.out.println("\nShortest word: " + wordTable[result[0]][0] +
                           " (Length: " + wordTable[result[0]][1] + ")");
        System.out.println("Longest word: " + wordTable[result[1]][0] +
                           " (Length: " + wordTable[result[1]][1] + ")");
    }
}
