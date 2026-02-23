import java.util.Scanner;

public class NumberOfQuestionForAddition {
	/** Main method*/
	public static void main(String[] args) {
		// Scanner class
		Scanner input = new Scanner(System.in);
		
		// Prompt user for answer
		System.out.print("Enter number of question: ");
		int numberOfQuestion = input.nextInt();
				
		// Count for correct and wrong
		int correctCount = 0;
		int wrongCount = 0;

		for (int i = 1; i <= numberOfQuestion; i++) {
			// Random number for question
			int number = (int)(Math.random() * 100);

			// Extracting two numbers for question
			int number1 = number / 10;
			int number2 = number % 10;

			// Question for user
			System.out.print(number1 + " + " + number2 + " = ");
			int answer = input.nextInt();
			
			if ((number1 + number2) == answer) {
				correctCount++;
			}
			else {
				wrongCount++;
			}
		}
		// Display message
		System.out.println("The amount of correct question is " + correctCount);
		System.out.println("The amount of wrong question is " + wrongCount);
	}
}