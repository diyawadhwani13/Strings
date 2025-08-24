import java.util.Scanner;

public class StringMethods{
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		// TODO: Ask user for their full name (first and last name)
		// TODO: Ask user for their favorite programming language
		// TODO: Ask user for a sentence about their programming experience
		// TODO: Process the input:
		// 1. Extract first and last name separately
		// 2. Count total characters in the sentence (excluding spaces)
		// 3. Convert programming language to uppercase
		// 4. Display a formatted summary
		
		System.out.println("Enter your full name: ");
		String name = scanner.nextLine();
		
		System.out.println("Enter your favourite programming language: ");
		String language = scanner.nextLine();
		
		System.out.println("Enter a sentence about your programming experience: ");
		String experience = scanner.nextLine();
		
		String[] nameArray = name.split(" ");
		for (String x : nameArray){
			System.out.println(x);
		}
		
		int charcount = experience.length();
		System.out.println("The total number of characters in your string is: " +charcount);
		
		System.out.println(language.toUpperCase());
		
			
		
		
		scanner.close();
		}
}