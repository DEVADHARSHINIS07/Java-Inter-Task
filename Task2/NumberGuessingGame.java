import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int totalScore = 0;
        String choice = "y";

        System.out.println("Welcome to Number Guessing Game!");

        while (choice.equalsIgnoreCase("y")) {
            int number = rand.nextInt(100) + 1;
            int guess = 0;
            int attempts = 0;

            System.out.println("\nGuess a number between 1 and 100. You have 7 chances.");

            while (guess != number && attempts < 7) {
                System.out.print("Enter your guess: ");

                // check whether user typed a number
                if (!sc.hasNextInt()) {
                    System.out.println("Please enter numbers only.");
                    sc.next();
                    continue;
                }

                guess = sc.nextInt();
                attempts++;

                if (guess > number) {
                    System.out.println("Too high! Try a lower number.");
                } else if (guess < number) {
                    System.out.println("Too low! Try a higher number.");
                }
            }

            if (guess == number) {
                int score = (8 - attempts) * 10;
                totalScore = totalScore + score;
                System.out.println("Correct! You took " + attempts + " attempts.");
                System.out.println("You got " + score + " points.");
            } else {
                System.out.println("Game over! The number was " + number);
            }

            System.out.println("Total score: " + totalScore);
            System.out.print("Do you want to play again? (y/n): ");
            choice = sc.next();
        }

        System.out.println("Thank you for playing!");
        sc.close();
    }
}
