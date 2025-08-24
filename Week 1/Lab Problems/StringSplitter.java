import java.util.Scanner;

public class StringSplitter {

   
    public static int findLength(String str) {
        int count = 0;
        try {
            while (true) {
                str.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {
        
        }
        return count;
    }

   
    public static String[] customSplit(String str) {
        int len = findLength(str);

        
        int wordCount = 1;  
        for (int i = 0; i < len; i++) {
            if (str.charAt(i) == ' ') {
                wordCount++;
            }
        }

      
        int[] spaceIndexes = new int[wordCount + 1]; 
        int index = 0;
        for (int i = 0; i < len; i++) {
            if (str.charAt(i) == ' ') {
                spaceIndexes[index++] = i;
            }
        }
        spaceIndexes[index] = len;  

        // Extract words
        String[] words = new String[wordCount];
        int start = 0;
        int wordIndex = 0;
        for (int i = 0; i < wordCount; i++) {
            int end = spaceIndexes[i];
            String word = "";
            for (int j = start; j < end; j++) {
                word += str.charAt(j);
            }
            words[wordIndex++] = word;
            start = end + 1;  // move after space
        }

        return words;
    }

    // d. Method to compare two string arrays
    public static boolean compareArrays(String[] arr1, String[] arr2) {
        if (arr1.length != arr2.length) return false;
        for (int i = 0; i < arr1.length; i++) {
            if (!arr1[i].equals(arr2[i])) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // a. Take user input
        System.out.print("Enter a sentence: ");
        String input = sc.nextLine();

        // c. User defined custom split
        String[] customWords = customSplit(input);

        // e. Built-in split
        String[] builtInWords = input.split(" ");

        // Print custom result
        System.out.println("\nCustom Split Result:");
        for (String word : customWords) {
            System.out.println(word);
        }

        // Print built-in result
        System.out.println("\nBuilt-in Split Result:");
        for (String word : builtInWords) {
            System.out.println(word);
        }

        // d. Compare arrays
        boolean isSame = compareArrays(customWords, builtInWords);
        System.out.println("\nAre both results same? " + isSame);
    }
}
